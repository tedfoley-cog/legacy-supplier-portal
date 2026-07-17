package com.meridianaero.sqp.testutil;

import java.math.BigInteger;
import java.security.MessageDigest;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;

/**
 * In-memory H2 database in MySQL compatibility mode used as the fixture
 * store for the characterization-test baseline. Points AppConfig at the
 * fixture via system properties so production code under test is exercised
 * unchanged.
 */
public final class TestDb {

    public static final String URL =
        "jdbc:h2:mem:sqp;MODE=MySQL;DATABASE_TO_LOWER=TRUE;DB_CLOSE_DELAY=-1";

    public static void install() throws SQLException {
        System.setProperty("SQP_DB_URL", URL);
        System.setProperty("SQP_DB_USER", "sa");
        System.setProperty("SQP_DB_PASSWORD", "sa-test-password");
        Connection conn = DriverManager.getConnection(URL, "sa", "sa-test-password");
        try {
            Statement stmt = conn.createStatement();
            stmt.execute("CREATE ALIAS IF NOT EXISTS MD5 FOR "
                + "\"com.meridianaero.sqp.testutil.TestDb.md5\"");
            stmt.execute("CREATE TABLE IF NOT EXISTS app_user ("
                + "user_id BIGINT AUTO_INCREMENT PRIMARY KEY, "
                + "username VARCHAR(64) NOT NULL, "
                + "password_md5 CHAR(32) NOT NULL)");
            stmt.execute("CREATE TABLE IF NOT EXISTS quality_escape ("
                + "escape_id BIGINT PRIMARY KEY, "
                + "supplier_code VARCHAR(16), "
                + "supplier_name VARCHAR(128), "
                + "part_number VARCHAR(64), "
                + "nc_code VARCHAR(16), "
                + "description VARCHAR(1024), "
                + "severity VARCHAR(16), "
                + "status VARCHAR(16), "
                + "reported_date TIMESTAMP, "
                + "reported_by VARCHAR(64), "
                + "car_number VARCHAR(32))");
            stmt.execute("DELETE FROM app_user");
            stmt.execute("DELETE FROM quality_escape");
            stmt.close();
        } finally {
            conn.close();
        }
    }

    public static void addUser(String username, String password) throws SQLException {
        Connection conn = DriverManager.getConnection(URL, "sa", "sa-test-password");
        try {
            PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO app_user (username, password_md5) VALUES (?, ?)");
            ps.setString(1, username);
            ps.setString(2, md5(password));
            ps.executeUpdate();
            ps.close();
        } finally {
            conn.close();
        }
    }

    public static void addEscape(long id, String supplierCode, String supplierName,
            String partNumber, String ncCode, String description, String severity,
            String status, Timestamp reportedDate, String reportedBy, String carNumber)
            throws SQLException {
        Connection conn = DriverManager.getConnection(URL, "sa", "sa-test-password");
        try {
            PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO quality_escape (escape_id, supplier_code, supplier_name, "
                + "part_number, nc_code, description, severity, status, reported_date, "
                + "reported_by, car_number) VALUES (?,?,?,?,?,?,?,?,?,?,?)");
            ps.setLong(1, id);
            ps.setString(2, supplierCode);
            ps.setString(3, supplierName);
            ps.setString(4, partNumber);
            ps.setString(5, ncCode);
            ps.setString(6, description);
            ps.setString(7, severity);
            ps.setString(8, status);
            ps.setTimestamp(9, reportedDate);
            ps.setString(10, reportedBy);
            ps.setString(11, carNumber);
            ps.executeUpdate();
            ps.close();
        } finally {
            conn.close();
        }
    }

    /** MySQL-compatible MD5(): lower-case hex digest. Registered as an H2 alias. */
    public static String md5(String input) {
        if (input == null) {
            return null;
        }
        try {
            MessageDigest digest = MessageDigest.getInstance("MD5");
            byte[] hash = digest.digest(input.getBytes("UTF-8"));
            String hex = new BigInteger(1, hash).toString(16);
            while (hex.length() < 32) {
                hex = "0" + hex;
            }
            return hex;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private TestDb() {
    }
}

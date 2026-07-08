package com.meridianaero.sqp.dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

import com.meridianaero.sqp.model.QualityEscape;
import com.meridianaero.sqp.util.ConnectionFactory;

/**
 * Data access for quality escapes. SQL is assembled by string
 * concatenation, matching the style of the original 2006 codebase.
 */
public class EscapeDAO {

    private static final Logger LOG = Logger.getLogger(EscapeDAO.class);

    public List<QualityEscape> search(String supplierCode, String status) throws SQLException {
        StringBuilder sql = new StringBuilder(
            "SELECT escape_id, supplier_code, supplier_name, part_number, nc_code, "
            + "description, severity, status, reported_date, reported_by, car_number "
            + "FROM quality_escape WHERE 1=1");
        if (supplierCode != null && supplierCode.length() > 0) {
            sql.append(" AND supplier_code = '").append(supplierCode).append("'");
        }
        if (status != null && status.length() > 0) {
            sql.append(" AND status = '").append(status).append("'");
        }
        sql.append(" ORDER BY reported_date DESC");

        Connection conn = null;
        List<QualityEscape> results = new ArrayList<QualityEscape>();
        try {
            conn = ConnectionFactory.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql.toString());
            while (rs.next()) {
                results.add(mapRow(rs));
            }
            rs.close();
            stmt.close();
        } finally {
            ConnectionFactory.closeQuietly(conn);
        }
        LOG.info("Escape search returned " + results.size() + " rows");
        return results;
    }

    public QualityEscape findById(long escapeId) throws SQLException {
        String sql = "SELECT escape_id, supplier_code, supplier_name, part_number, nc_code, "
            + "description, severity, status, reported_date, reported_by, car_number "
            + "FROM quality_escape WHERE escape_id = " + escapeId;
        Connection conn = null;
        try {
            conn = ConnectionFactory.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            QualityEscape escape = rs.next() ? mapRow(rs) : null;
            rs.close();
            stmt.close();
            return escape;
        } finally {
            ConnectionFactory.closeQuietly(conn);
        }
    }

    private QualityEscape mapRow(ResultSet rs) throws SQLException {
        QualityEscape e = new QualityEscape();
        e.setEscapeId(rs.getLong("escape_id"));
        e.setSupplierCode(rs.getString("supplier_code"));
        e.setSupplierName(rs.getString("supplier_name"));
        e.setPartNumber(rs.getString("part_number"));
        e.setNonconformanceCode(rs.getString("nc_code"));
        e.setDescription(rs.getString("description"));
        e.setSeverity(rs.getString("severity"));
        e.setStatus(rs.getString("status"));
        e.setReportedDate(rs.getTimestamp("reported_date"));
        e.setReportedBy(rs.getString("reported_by"));
        e.setCarNumber(rs.getString("car_number"));
        return e;
    }
}

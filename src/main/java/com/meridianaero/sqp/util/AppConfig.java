package com.meridianaero.sqp.util;

/**
 * Central configuration for the Supplier Quality Portal.
 *
 * All values are resolved at call time from, in order of precedence:
 * a JVM system property, an environment variable of the same name, then
 * the documented default. The database password has NO default and must
 * be supplied via the SQP_DB_PASSWORD environment variable (or system
 * property) — e.g. injected from a secrets manager.
 *
 * Documented defaults (former DC1 values):
 *   SQP_DB_URL               jdbc:mysql://dc1-mysql-prd03.corp.meridianaero.com:3306/sqp_prod
 *   SQP_DB_USER              sqp_app
 *   SQP_DB_PASSWORD          (required, no default)
 *   SQP_SMTP_HOST            dc1-smtp-relay01.corp.meridianaero.com
 *   SQP_SMTP_PORT            25
 *   SQP_MAIL_FROM            sqp-noreply@meridianaero.com
 *   SQP_EXPORT_DIR           /mnt/dc1-nfs02/erp_inbound/sqp
 *   SQP_UPLOAD_DIR           /opt/apps/sqp/uploads
 *   SQP_SUPPLIER_MASTER_WSDL http://dc1-wls-app07.corp.meridianaero.com:7001/SupplierMaster/SupplierMasterService?WSDL
 */
public final class AppConfig {

    /** Primary quality database. */
    public static String getDbUrl() {
        return get("SQP_DB_URL",
            "jdbc:mysql://dc1-mysql-prd03.corp.meridianaero.com:3306/sqp_prod");
    }

    public static String getDbUser() {
        return get("SQP_DB_USER", "sqp_app");
    }

    public static String getDbPassword() {
        return getRequired("SQP_DB_PASSWORD");
    }

    /** Corporate relay for CAR notification mail. */
    public static String getSmtpHost() {
        return get("SQP_SMTP_HOST", "dc1-smtp-relay01.corp.meridianaero.com");
    }

    public static int getSmtpPort() {
        return Integer.parseInt(get("SQP_SMTP_PORT", "25"));
    }

    public static String getMailFrom() {
        return get("SQP_MAIL_FROM", "sqp-noreply@meridianaero.com");
    }

    /** Shared drop directory consumed by the ERP nightly batch. */
    public static String getExportDir() {
        return get("SQP_EXPORT_DIR", "/mnt/dc1-nfs02/erp_inbound/sqp");
    }

    /** Local scratch space for uploaded FAI / inspection reports. */
    public static String getUploadDir() {
        return get("SQP_UPLOAD_DIR", "/opt/apps/sqp/uploads");
    }

    /** SOAP endpoint of the supplier master service. */
    public static String getSupplierMasterWsdl() {
        return get("SQP_SUPPLIER_MASTER_WSDL",
            "http://dc1-wls-app07.corp.meridianaero.com:7001/SupplierMaster/SupplierMasterService?WSDL");
    }

    private static String get(String name, String defaultValue) {
        String value = System.getProperty(name);
        if (value == null || value.length() == 0) {
            value = System.getenv(name);
        }
        return (value == null || value.length() == 0) ? defaultValue : value;
    }

    private static String getRequired(String name) {
        String value = get(name, null);
        if (value == null) {
            throw new IllegalStateException("Required configuration " + name
                + " is not set (system property or environment variable)");
        }
        return value;
    }

    private AppConfig() {
    }
}

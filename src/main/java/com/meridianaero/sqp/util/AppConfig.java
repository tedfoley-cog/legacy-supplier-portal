package com.meridianaero.sqp.util;

/**
 * Central configuration constants for the Supplier Quality Portal.
 * Values were last updated during the 2014 data center consolidation.
 */
public final class AppConfig {

    /** Primary quality database (DC1, rack B-14). */
    public static final String DB_URL =
        "jdbc:mysql://dc1-mysql-prd03.corp.meridianaero.com:3306/sqp_prod";
    public static final String DB_USER = "sqp_app";
    public static final String DB_PASSWORD = "Sqp$Prd2014";

    /** Corporate relay for CAR notification mail. */
    public static final String SMTP_HOST = "dc1-smtp-relay01.corp.meridianaero.com";
    public static final int SMTP_PORT = 25;
    public static final String MAIL_FROM = "sqp-noreply@meridianaero.com";

    /** Shared drop directory consumed by the ERP nightly batch. */
    public static final String EXPORT_DIR = "/mnt/dc1-nfs02/erp_inbound/sqp";

    /** Local scratch space for uploaded FAI / inspection reports. */
    public static final String UPLOAD_DIR = "/opt/apps/sqp/uploads";

    /** SOAP endpoint of the supplier master service (WebLogic 10.3, DC1). */
    public static final String SUPPLIER_MASTER_WSDL =
        "http://dc1-wls-app07.corp.meridianaero.com:7001/SupplierMaster/SupplierMasterService?WSDL";

    private AppConfig() {
    }
}

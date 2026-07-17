# Supplier Quality Portal (SQP)

Internal web application for tracking supplier quality escapes, corrective
action requests (CARs), and first-article inspection reports.

Maintained by the Supplier Quality Engineering tools group. Original
development 2006; last major release 2.4 (2014).

## Runtime

- Java 7 (Oracle JDK 1.7.0_80) on Apache Tomcat 6.0.53
- Apache Struts 1.2.9
- MySQL 5.5 (`dc1-mysql-prd03`, schema `sqp_prod`)
- Deployed on `dc1-tomcat-app02.corp.meridianaero.com`

## Configuration

All runtime configuration is resolved from environment variables (or JVM
system properties), with the former DC1 values as defaults — see
`src/main/java/com/meridianaero/sqp/util/AppConfig.java` for the full list
(`SQP_DB_URL`, `SQP_DB_USER`, `SQP_SMTP_HOST`, `SQP_SMTP_PORT`,
`SQP_MAIL_FROM`, `SQP_EXPORT_DIR`, `SQP_UPLOAD_DIR`,
`SQP_SUPPLIER_MASTER_WSDL`).

`SQP_DB_PASSWORD` is **required** and has no default: it must be supplied
from a secrets manager / environment injection. The previously committed
`sqp_app` password has been removed from source and must be rotated.

## Build

```
mvn package
```

Copy `target/sqp.war` to the Tomcat `webapps/` directory on the app server.

## Operational notes

- The ERP nightly batch consumes `SQP_OPEN_YYYYMMDD.csv` from the
  `/mnt/dc1-nfs02/erp_inbound/sqp` NFS mount. The extract is produced by a
  cron entry on the app server that curls `nightlyExport.do` at 02:15.
- Uploaded FAI/inspection reports are stored under `/opt/apps/sqp/uploads`
  on the app server's local disk. This directory is on the nightly TSM
  backup schedule.
- CAR notification mail goes through `dc1-smtp-relay01`.
- There is no test suite. Regression checks are performed manually against
  the QA instance on `dc1-tomcat-qa01` before each release.

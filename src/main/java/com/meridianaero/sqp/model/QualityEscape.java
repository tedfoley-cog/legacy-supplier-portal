package com.meridianaero.sqp.model;

import java.io.Serializable;
import java.util.Date;

/**
 * A supplier quality escape: nonconforming material that reached
 * receiving inspection or the shop floor.
 */
public class QualityEscape implements Serializable {

    private static final long serialVersionUID = 1L;

    private long escapeId;
    private String supplierCode;
    private String supplierName;
    private String partNumber;
    private String nonconformanceCode;
    private String description;
    private String severity;      // MINOR / MAJOR / CRITICAL
    private String status;        // OPEN / CAR_ISSUED / CLOSED
    private Date reportedDate;
    private String reportedBy;
    private String carNumber;     // corrective action request, if issued

    public long getEscapeId() { return escapeId; }
    public void setEscapeId(long escapeId) { this.escapeId = escapeId; }

    public String getSupplierCode() { return supplierCode; }
    public void setSupplierCode(String supplierCode) { this.supplierCode = supplierCode; }

    public String getSupplierName() { return supplierName; }
    public void setSupplierName(String supplierName) { this.supplierName = supplierName; }

    public String getPartNumber() { return partNumber; }
    public void setPartNumber(String partNumber) { this.partNumber = partNumber; }

    public String getNonconformanceCode() { return nonconformanceCode; }
    public void setNonconformanceCode(String nonconformanceCode) { this.nonconformanceCode = nonconformanceCode; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getSeverity() { return severity; }
    public void setSeverity(String severity) { this.severity = severity; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Date getReportedDate() { return reportedDate; }
    public void setReportedDate(Date reportedDate) { this.reportedDate = reportedDate; }

    public String getReportedBy() { return reportedBy; }
    public void setReportedBy(String reportedBy) { this.reportedBy = reportedBy; }

    public String getCarNumber() { return carNumber; }
    public void setCarNumber(String carNumber) { this.carNumber = carNumber; }
}

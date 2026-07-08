package com.meridianaero.sqp.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.action.ActionMessage;
import org.apache.struts.upload.FormFile;

public class ReportUploadForm extends ActionForm {

    private static final long serialVersionUID = 1L;

    private String escapeId;
    private String reportType;   // FAI / INSPECTION / CAR_RESPONSE
    private FormFile reportFile;

    public String getEscapeId() { return escapeId; }
    public void setEscapeId(String escapeId) { this.escapeId = escapeId; }

    public String getReportType() { return reportType; }
    public void setReportType(String reportType) { this.reportType = reportType; }

    public FormFile getReportFile() { return reportFile; }
    public void setReportFile(FormFile reportFile) { this.reportFile = reportFile; }

    public ActionErrors validate(ActionMapping mapping, HttpServletRequest request) {
        ActionErrors errors = new ActionErrors();
        if (reportFile == null || reportFile.getFileSize() == 0) {
            errors.add("reportFile", new ActionMessage("error.file.required"));
        }
        return errors;
    }
}

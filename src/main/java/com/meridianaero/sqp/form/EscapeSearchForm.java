package com.meridianaero.sqp.form;

import org.apache.struts.action.ActionForm;

public class EscapeSearchForm extends ActionForm {

    private static final long serialVersionUID = 1L;

    private String supplierCode;
    private String status;

    public String getSupplierCode() { return supplierCode; }
    public void setSupplierCode(String supplierCode) { this.supplierCode = supplierCode; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}

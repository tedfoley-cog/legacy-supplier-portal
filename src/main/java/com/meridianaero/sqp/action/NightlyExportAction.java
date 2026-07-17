package com.meridianaero.sqp.action;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import com.meridianaero.sqp.dao.EscapeDAO;
import com.meridianaero.sqp.model.QualityEscape;
import com.meridianaero.sqp.util.AppConfig;

/**
 * Writes the open-escape extract consumed by the ERP nightly batch.
 * Invoked at 02:15 by a cron entry on the app server:
 *   15 2 * * * curl -s http://localhost:8080/sqp/nightlyExport.do
 */
public class NightlyExportAction extends Action {

    private static final Logger LOG = Logger.getLogger(NightlyExportAction.class);
    private static final SimpleDateFormat STAMP = new SimpleDateFormat("yyyyMMdd");

    private final EscapeDAO escapeDAO = new EscapeDAO();

    public ActionForward execute(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) throws Exception {

        List<QualityEscape> open = escapeDAO.search(null, "OPEN");

        String fileName = AppConfig.getExportDir() + "/SQP_OPEN_" + STAMP.format(new Date()) + ".csv";
        PrintWriter writer = new PrintWriter(new FileWriter(fileName));
        try {
            writer.println("ESCAPE_ID,SUPPLIER_CODE,PART_NUMBER,NC_CODE,SEVERITY,REPORTED_DATE");
            for (QualityEscape e : open) {
                writer.println(e.getEscapeId() + "," + e.getSupplierCode() + ","
                    + e.getPartNumber() + "," + e.getNonconformanceCode() + ","
                    + e.getSeverity() + "," + e.getReportedDate());
            }
        } finally {
            writer.close();
        }
        LOG.info("Wrote " + open.size() + " open escapes to " + fileName);
        return mapping.findForward("success");
    }
}

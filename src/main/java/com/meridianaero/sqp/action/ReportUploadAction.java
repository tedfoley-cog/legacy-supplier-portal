package com.meridianaero.sqp.action;

import java.io.File;
import java.io.FileOutputStream;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.upload.FormFile;

import com.meridianaero.sqp.form.ReportUploadForm;
import com.meridianaero.sqp.util.AppConfig;
import com.meridianaero.sqp.util.MailNotifier;

/**
 * Stores uploaded FAI / inspection reports on the local application
 * server disk and notifies the supplier quality engineer on duty.
 */
public class ReportUploadAction extends Action {

    private static final Logger LOG = Logger.getLogger(ReportUploadAction.class);

    public ActionForward execute(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) throws Exception {

        ReportUploadForm uploadForm = (ReportUploadForm) form;
        FormFile file = uploadForm.getReportFile();

        File targetDir = new File(AppConfig.getUploadDir(), uploadForm.getEscapeId());
        if (!targetDir.exists()) {
            targetDir.mkdirs();
        }
        File target = new File(targetDir, file.getFileName());

        FileOutputStream out = new FileOutputStream(target);
        try {
            out.write(file.getFileData());
        } finally {
            out.close();
        }
        LOG.info("Stored report at " + target.getAbsolutePath());

        MailNotifier.notifySqeOnDuty(
            "New " + uploadForm.getReportType() + " report for escape " + uploadForm.getEscapeId(),
            "File " + file.getFileName() + " was uploaded to " + target.getAbsolutePath());

        return mapping.findForward("success");
    }
}

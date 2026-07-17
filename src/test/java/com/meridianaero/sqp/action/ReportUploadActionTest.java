package com.meridianaero.sqp.action;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;

import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.upload.FormFile;
import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;

import com.meridianaero.sqp.form.ReportUploadForm;
import com.meridianaero.sqp.testutil.TestDb;

/**
 * Characterization tests for the report upload path layout:
 * {UPLOAD_DIR}/{escapeId}/{fileName} with directory auto-creation.
 */
public class ReportUploadActionTest {

    @Rule
    public TemporaryFolder tmp = new TemporaryFolder();

    private final ReportUploadAction action = new ReportUploadAction();
    private ActionMapping mapping;

    @Before
    public void setUp() throws Exception {
        TestDb.install();
        System.setProperty("SQP_UPLOAD_DIR", tmp.getRoot().getAbsolutePath());
        // Point the notification mail at a closed local port; the notifier
        // logs and swallows delivery failures.
        System.setProperty("SQP_SMTP_HOST", "127.0.0.1");
        System.setProperty("SQP_SMTP_PORT", "1");
        mapping = new ActionMapping();
        mapping.addForwardConfig(new ActionForward("success", "/index.jsp", false));
    }

    @Test
    public void storesFileUnderUploadDirSlashEscapeIdSlashFileName() throws Exception {
        ReportUploadForm form = new ReportUploadForm();
        form.setEscapeId("101");
        form.setReportType("FAI");
        form.setReportFile(new StubFormFile("fai-report.pdf", "pdf-bytes".getBytes("UTF-8")));

        ActionForward forward = action.execute(mapping, form, null, null);
        assertEquals("success", forward.getName());

        File stored = new File(new File(tmp.getRoot(), "101"), "fai-report.pdf");
        assertTrue("expected upload at " + stored, stored.exists());
        byte[] content = new byte[(int) stored.length()];
        FileInputStream in = new FileInputStream(stored);
        try {
            assertEquals(content.length, in.read(content));
        } finally {
            in.close();
        }
        assertEquals("pdf-bytes", new String(content, "UTF-8"));
    }

    private static final class StubFormFile implements FormFile {
        private final String fileName;
        private final byte[] data;

        StubFormFile(String fileName, byte[] data) {
            this.fileName = fileName;
            this.data = data;
        }

        public String getFileName() { return fileName; }
        public void setFileName(String fileName) { }
        public byte[] getFileData() { return data; }
        public int getFileSize() { return data.length; }
        public void setFileSize(int fileSize) { }
        public String getContentType() { return "application/octet-stream"; }
        public void setContentType(String contentType) { }
        public InputStream getInputStream() { return new ByteArrayInputStream(data); }
        public void destroy() { }
    }
}

package com.meridianaero.sqp.action;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;

import com.meridianaero.sqp.testutil.TestDb;

/**
 * Characterization tests for the nightly ERP export: the
 * SQP_OPEN_YYYYMMDD.csv file name and the exact header/row byte contract
 * the ERP nightly batch depends on.
 */
public class NightlyExportActionTest {

    @Rule
    public TemporaryFolder tmp = new TemporaryFolder();

    private final NightlyExportAction action = new NightlyExportAction();
    private ActionMapping mapping;

    @Before
    public void setUp() throws Exception {
        TestDb.install();
        System.setProperty("SQP_EXPORT_DIR", tmp.getRoot().getAbsolutePath());
        mapping = new ActionMapping();
        mapping.addForwardConfig(new ActionForward("success", "/index.jsp", false));
    }

    @Test
    public void writesOpenEscapesCsvWithDateStampedNameAndExactFormat() throws Exception {
        TestDb.addEscape(301, "SUP-A", "Acme Aero", "PN-1", "NC-01", "Cracked flange",
            "MAJOR", "OPEN", Timestamp.valueOf("2026-07-01 10:00:00"), "jsmith", null);
        TestDb.addEscape(302, "SUP-B", "Bolt Bros", "PN-2", "NC-02", "Wrong alloy",
            "CRITICAL", "OPEN", Timestamp.valueOf("2026-07-03 09:30:00"), "mlee", "CAR-77");
        TestDb.addEscape(303, "SUP-A", "Acme Aero", "PN-3", "NC-03", "Scratched surface",
            "MINOR", "CLOSED", Timestamp.valueOf("2026-07-02 14:15:00"), "jsmith", "CAR-42");

        ActionForward forward = action.execute(mapping, null, null, null);
        assertEquals("success", forward.getName());

        String stamp = new SimpleDateFormat("yyyyMMdd").format(new Date());
        File csv = new File(tmp.getRoot(), "SQP_OPEN_" + stamp + ".csv");
        assertTrue("expected export file " + csv, csv.exists());

        List<String> lines = readLines(csv);
        assertEquals(3, lines.size());
        assertEquals("ESCAPE_ID,SUPPLIER_CODE,PART_NUMBER,NC_CODE,SEVERITY,REPORTED_DATE",
            lines.get(0));
        // Open escapes only, ordered by reported_date DESC; dates in
        // java.sql.Timestamp.toString() form.
        assertEquals("302,SUP-B,PN-2,NC-02,CRITICAL,2026-07-03 09:30:00.0", lines.get(1));
        assertEquals("301,SUP-A,PN-1,NC-01,MAJOR,2026-07-01 10:00:00.0", lines.get(2));
    }

    @Test
    public void writesHeaderOnlyFileWhenNoOpenEscapes() throws Exception {
        action.execute(mapping, null, null, null);
        String stamp = new SimpleDateFormat("yyyyMMdd").format(new Date());
        List<String> lines = readLines(new File(tmp.getRoot(), "SQP_OPEN_" + stamp + ".csv"));
        assertEquals(1, lines.size());
        assertEquals("ESCAPE_ID,SUPPLIER_CODE,PART_NUMBER,NC_CODE,SEVERITY,REPORTED_DATE",
            lines.get(0));
    }

    private static List<String> readLines(File file) throws Exception {
        List<String> lines = new ArrayList<String>();
        BufferedReader reader = new BufferedReader(new FileReader(file));
        try {
            String line;
            while ((line = reader.readLine()) != null) {
                lines.add(line);
            }
        } finally {
            reader.close();
        }
        return lines;
    }
}

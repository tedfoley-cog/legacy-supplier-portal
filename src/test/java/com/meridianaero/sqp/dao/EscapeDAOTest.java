package com.meridianaero.sqp.dao;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import java.sql.Timestamp;
import java.util.List;

import org.junit.Before;
import org.junit.Test;

import com.meridianaero.sqp.model.QualityEscape;
import com.meridianaero.sqp.testutil.TestDb;

/**
 * Characterization tests for escape search (filter combinations, ordering
 * by reported_date DESC) and findById found/not-found paths.
 */
public class EscapeDAOTest {

    private final EscapeDAO dao = new EscapeDAO();

    @Before
    public void setUp() throws Exception {
        TestDb.install();
        TestDb.addEscape(101, "SUP-A", "Acme Aero", "PN-1", "NC-01", "Cracked flange",
            "MAJOR", "OPEN", Timestamp.valueOf("2026-07-01 10:00:00"), "jsmith", null);
        TestDb.addEscape(102, "SUP-B", "Bolt Bros", "PN-2", "NC-02", "Wrong alloy",
            "CRITICAL", "OPEN", Timestamp.valueOf("2026-07-03 09:30:00"), "mlee", "CAR-77");
        TestDb.addEscape(103, "SUP-A", "Acme Aero", "PN-3", "NC-03", "Scratched surface",
            "MINOR", "CLOSED", Timestamp.valueOf("2026-07-02 14:15:00"), "jsmith", "CAR-42");
    }

    @Test
    public void searchWithNoFiltersReturnsAllOrderedByReportedDateDesc() throws Exception {
        List<QualityEscape> results = dao.search(null, null);
        assertEquals(3, results.size());
        assertEquals(102, results.get(0).getEscapeId());
        assertEquals(103, results.get(1).getEscapeId());
        assertEquals(101, results.get(2).getEscapeId());
    }

    @Test
    public void searchEmptyStringsBehaveLikeNoFilters() throws Exception {
        assertEquals(3, dao.search("", "").size());
    }

    @Test
    public void searchBySupplierCode() throws Exception {
        List<QualityEscape> results = dao.search("SUP-A", null);
        assertEquals(2, results.size());
        assertEquals(103, results.get(0).getEscapeId());
        assertEquals(101, results.get(1).getEscapeId());
    }

    @Test
    public void searchByStatus() throws Exception {
        List<QualityEscape> results = dao.search(null, "OPEN");
        assertEquals(2, results.size());
        assertEquals(102, results.get(0).getEscapeId());
        assertEquals(101, results.get(1).getEscapeId());
    }

    @Test
    public void searchBySupplierCodeAndStatus() throws Exception {
        List<QualityEscape> results = dao.search("SUP-A", "OPEN");
        assertEquals(1, results.size());
        assertEquals(101, results.get(0).getEscapeId());
    }

    @Test
    public void searchWithNoMatchesReturnsEmptyList() throws Exception {
        assertEquals(0, dao.search("SUP-Z", null).size());
    }

    @Test
    public void findByIdMapsAllColumns() throws Exception {
        QualityEscape e = dao.findById(102);
        assertEquals(102, e.getEscapeId());
        assertEquals("SUP-B", e.getSupplierCode());
        assertEquals("Bolt Bros", e.getSupplierName());
        assertEquals("PN-2", e.getPartNumber());
        assertEquals("NC-02", e.getNonconformanceCode());
        assertEquals("Wrong alloy", e.getDescription());
        assertEquals("CRITICAL", e.getSeverity());
        assertEquals("OPEN", e.getStatus());
        assertEquals(Timestamp.valueOf("2026-07-03 09:30:00"), e.getReportedDate());
        assertEquals("mlee", e.getReportedBy());
        assertEquals("CAR-77", e.getCarNumber());
    }

    @Test
    public void findByIdReturnsNullWhenMissing() throws Exception {
        assertNull(dao.findById(999));
    }
}

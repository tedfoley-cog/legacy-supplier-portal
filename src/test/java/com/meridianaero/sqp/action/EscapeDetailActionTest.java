package com.meridianaero.sqp.action;

import static org.junit.Assert.assertEquals;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.sql.Timestamp;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.junit.Before;
import org.junit.Test;
import org.mockito.ArgumentCaptor;

import com.meridianaero.sqp.model.QualityEscape;
import com.meridianaero.sqp.testutil.TestDb;

/**
 * Characterization tests for the escape detail found/not-found paths.
 */
public class EscapeDetailActionTest {

    private final EscapeDetailAction action = new EscapeDetailAction();
    private ActionMapping mapping;
    private HttpServletRequest request;

    @Before
    public void setUp() throws Exception {
        TestDb.install();
        TestDb.addEscape(201, "SUP-C", "Cirrus Castings", "PN-9", "NC-04", "Porosity",
            "MAJOR", "CAR_ISSUED", Timestamp.valueOf("2026-06-15 08:00:00"), "kwong", "CAR-88");
        mapping = new ActionMapping();
        mapping.addForwardConfig(new ActionForward("success", "/escapeDetail.jsp", false));
        mapping.addForwardConfig(new ActionForward("notfound", "/escapeSearch.jsp", false));
        request = mock(HttpServletRequest.class);
    }

    @Test
    public void existingEscapeForwardsToSuccessWithRequestAttribute() throws Exception {
        when(request.getParameter("id")).thenReturn("201");
        ActionForward forward = action.execute(mapping, null, request, null);
        assertEquals("success", forward.getName());
        ArgumentCaptor<QualityEscape> captor = ArgumentCaptor.forClass(QualityEscape.class);
        verify(request).setAttribute(eq("escape"), captor.capture());
        assertEquals(201, captor.getValue().getEscapeId());
        assertEquals("SUP-C", captor.getValue().getSupplierCode());
    }

    @Test
    public void missingEscapeForwardsToNotfound() throws Exception {
        when(request.getParameter("id")).thenReturn("999");
        assertEquals("notfound", action.execute(mapping, null, request, null).getName());
    }
}

package com.meridianaero.sqp.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import com.meridianaero.sqp.dao.EscapeDAO;
import com.meridianaero.sqp.model.QualityEscape;

public class EscapeDetailAction extends Action {

    private final EscapeDAO escapeDAO = new EscapeDAO();

    public ActionForward execute(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) throws Exception {

        long escapeId = Long.parseLong(request.getParameter("id"));
        QualityEscape escape = escapeDAO.findById(escapeId);
        if (escape == null) {
            return mapping.findForward("notfound");
        }
        request.setAttribute("escape", escape);
        return mapping.findForward("success");
    }
}

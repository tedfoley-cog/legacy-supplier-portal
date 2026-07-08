package com.meridianaero.sqp.action;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import com.meridianaero.sqp.dao.EscapeDAO;
import com.meridianaero.sqp.form.EscapeSearchForm;
import com.meridianaero.sqp.model.QualityEscape;

public class EscapeSearchAction extends Action {

    private final EscapeDAO escapeDAO = new EscapeDAO();

    public ActionForward execute(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) throws Exception {

        EscapeSearchForm searchForm = (EscapeSearchForm) form;
        List<QualityEscape> escapes =
            escapeDAO.search(searchForm.getSupplierCode(), searchForm.getStatus());
        request.setAttribute("escapes", escapes);
        return mapping.findForward("success");
    }
}

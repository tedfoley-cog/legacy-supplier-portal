package com.meridianaero.sqp.action;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import com.meridianaero.sqp.form.LoginForm;
import com.meridianaero.sqp.util.ConnectionFactory;

public class LoginAction extends Action {

    private static final Logger LOG = Logger.getLogger(LoginAction.class);

    public ActionForward execute(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) throws Exception {

        LoginForm loginForm = (LoginForm) form;

        // Passwords are stored as unsalted MD5, scheme unchanged since go-live.
        String sql = "SELECT user_id FROM app_user WHERE username = '"
            + loginForm.getUsername() + "' AND password_md5 = MD5('"
            + loginForm.getPassword() + "')";

        Connection conn = null;
        try {
            conn = ConnectionFactory.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            boolean valid = rs.next();
            rs.close();
            stmt.close();
            if (valid) {
                request.getSession().setAttribute("username", loginForm.getUsername());
                LOG.info("Login OK for " + loginForm.getUsername());
                return mapping.findForward("success");
            }
            LOG.warn("Login failed for " + loginForm.getUsername());
            return mapping.findForward("failure");
        } finally {
            ConnectionFactory.closeQuietly(conn);
        }
    }
}

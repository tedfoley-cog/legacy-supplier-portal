package com.meridianaero.sqp.action;

import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.junit.Before;
import org.junit.Test;

import com.meridianaero.sqp.form.LoginForm;
import com.meridianaero.sqp.testutil.TestDb;

/**
 * Characterization tests for the login flow: unsalted-MD5 credential check
 * against the app_user table, "success"/"failure" forwards, and the session
 * username attribute.
 */
public class LoginActionTest {

    private final LoginAction action = new LoginAction();
    private ActionMapping mapping;
    private HttpServletRequest request;
    private HttpSession session;

    @Before
    public void setUp() throws Exception {
        TestDb.install();
        TestDb.addUser("jsmith", "correct-horse");
        mapping = new ActionMapping();
        mapping.addForwardConfig(new ActionForward("success", "/escapeSearch.jsp", false));
        mapping.addForwardConfig(new ActionForward("failure", "/login.jsp", false));
        request = mock(HttpServletRequest.class);
        session = mock(HttpSession.class);
        when(request.getSession()).thenReturn(session);
    }

    private ActionForward login(String username, String password) throws Exception {
        LoginForm form = new LoginForm();
        form.setUsername(username);
        form.setPassword(password);
        return action.execute(mapping, form, request, null);
    }

    @Test
    public void validCredentialsForwardToSuccessAndSetSessionUsername() throws Exception {
        ActionForward forward = login("jsmith", "correct-horse");
        assertEquals("success", forward.getName());
        verify(session).setAttribute("username", "jsmith");
    }

    @Test
    public void wrongPasswordForwardsToFailure() throws Exception {
        assertEquals("failure", login("jsmith", "wrong").getName());
    }

    @Test
    public void unknownUserForwardsToFailure() throws Exception {
        assertEquals("failure", login("nobody", "correct-horse").getName());
    }

    @Test
    public void sqlInjectionInUsernameDoesNotBypassAuth() throws Exception {
        assertEquals("failure", login("' OR '1'='1", "' OR '1'='1").getName());
    }
}

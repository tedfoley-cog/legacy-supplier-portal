<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html" %>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean" %>
<html>
<head><title>Supplier Quality Portal - Login</title></head>
<body>
<h2>Supplier Quality Portal</h2>
<html:errors/>
<html:form action="/login">
  <table>
    <tr>
      <td>Username:</td>
      <td><html:text property="username" size="20"/></td>
    </tr>
    <tr>
      <td>Password:</td>
      <td><html:password property="password" size="20"/></td>
    </tr>
    <tr>
      <td colspan="2"><html:submit value="Sign In"/></td>
    </tr>
  </table>
</html:form>
<p><small>Problems? Call the DC1 operations bridge at x4471.</small></p>
</body>
</html>

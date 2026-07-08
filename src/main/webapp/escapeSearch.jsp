<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html" %>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean" %>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic" %>
<html>
<head><title>Quality Escape Search</title></head>
<body>
<h2><bean:message key="title.search"/></h2>
<html:form action="/escapeSearch">
  <bean:message key="label.supplierCode"/>: <html:text property="supplierCode" size="10"/>
  <bean:message key="label.status"/>:
  <html:select property="status">
    <html:option value="">All</html:option>
    <html:option value="OPEN">Open</html:option>
    <html:option value="CAR_ISSUED">CAR Issued</html:option>
    <html:option value="CLOSED">Closed</html:option>
  </html:select>
  <html:submit value="Search"/>
</html:form>

<logic:present name="escapes">
  <table border="1" cellpadding="4">
    <tr>
      <th>ID</th><th>Supplier</th><th>Part</th><th>NC Code</th>
      <th>Severity</th><th>Status</th><th>Reported</th>
    </tr>
    <logic:iterate id="e" name="escapes">
      <tr>
        <td><a href="escapeDetail.do?id=<bean:write name="e" property="escapeId"/>">
          <bean:write name="e" property="escapeId"/></a></td>
        <td><bean:write name="e" property="supplierName"/></td>
        <td><bean:write name="e" property="partNumber"/></td>
        <td><bean:write name="e" property="nonconformanceCode"/></td>
        <td><bean:write name="e" property="severity"/></td>
        <td><bean:write name="e" property="status"/></td>
        <td><bean:write name="e" property="reportedDate"/></td>
      </tr>
    </logic:iterate>
  </table>
</logic:present>
</body>
</html>

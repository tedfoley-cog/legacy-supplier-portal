<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean" %>
<html>
<head><title>Escape Detail</title></head>
<body>
<h2><bean:message key="title.detail"/></h2>
<table border="0" cellpadding="4">
  <tr><td><b>Escape ID:</b></td><td><bean:write name="escape" property="escapeId"/></td></tr>
  <tr><td><b>Supplier:</b></td><td><bean:write name="escape" property="supplierName"/>
      (<bean:write name="escape" property="supplierCode"/>)</td></tr>
  <tr><td><b>Part Number:</b></td><td><bean:write name="escape" property="partNumber"/></td></tr>
  <tr><td><b>NC Code:</b></td><td><bean:write name="escape" property="nonconformanceCode"/></td></tr>
  <tr><td><b>Severity:</b></td><td><bean:write name="escape" property="severity"/></td></tr>
  <tr><td><b>Status:</b></td><td><bean:write name="escape" property="status"/></td></tr>
  <tr><td><b>CAR Number:</b></td><td><bean:write name="escape" property="carNumber"/></td></tr>
  <tr><td><b>Description:</b></td><td><bean:write name="escape" property="description"/></td></tr>
</table>
<p><a href="reportUpload.jsp">Upload inspection report</a> |
   <a href="escapeSearch.do">Back to search</a></p>
</body>
</html>

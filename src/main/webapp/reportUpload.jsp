<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html" %>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean" %>
<html>
<head><title>Upload Inspection Report</title></head>
<body>
<h2><bean:message key="title.upload"/></h2>
<html:errors/>
<html:form action="/reportUpload" enctype="multipart/form-data">
  Escape ID: <html:text property="escapeId" size="10"/><br/>
  Report Type:
  <html:select property="reportType">
    <html:option value="FAI">First Article Inspection</html:option>
    <html:option value="INSPECTION">Receiving Inspection</html:option>
    <html:option value="CAR_RESPONSE">CAR Response</html:option>
  </html:select><br/>
  File: <html:file property="reportFile"/><br/>
  <html:submit value="Upload"/>
</html:form>
</body>
</html>

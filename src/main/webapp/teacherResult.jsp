<%@ page language="java"
contentType="text/html; charset=ISO-8859-1"
pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Teacher Result</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="container mt-5">
<h2>Teacher Result Entry</h2>
<hr>
<%
Boolean success = (Boolean) request.getAttribute("success");
String message = (String) request.getAttribute("message");
if (success != null && success) {
%>
<h3 class="text-success"><%= message %></h3>
<%
} else {
%>
<h3 class="text-danger"><%= message != null ? message : "Insertion Failed" %></h3>
<%
}
%>
<a href="teacher.html" class="btn btn-success mt-3">Insert Another Result</a>
<a href="index.html" class="btn btn-secondary mt-3">Back to Home</a>
</body>
</html>

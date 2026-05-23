<%@ page language="java"
contentType="text/html; charset=ISO-8859-1"
pageEncoding="ISO-8859-1"%>
<%@ page import="com.app.model.Student" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Result Page</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="container mt-5">
<h2 class="text-success"> University Result</h2>
<hr>
<%Student s =(Student) request.getAttribute("student");
if(s != null) {
%>
<table class="table table-bordered">
<tr>
<th>PRN</th>
<th>Name</th>
<th>Sub1</th>
<th>Sub2</th>
<th>Sub3</th>
<th>Total</th>
<th>Percentage</th>
</tr>
<tr>
<td><%= s.getPrn() %></td>
<td><%= s.getName() %></td>
<td><%= s.getSub1() %></td>
<td><%= s.getSub2() %></td>
<td><%= s.getSub3() %></td>
<td><%= s.getTotal() %></td>
<td><%= s.getPercentage() %></td>
</tr>
</table>
<%
}
else {
%>
<h3 class="text-danger"> No Record Found</h3>
<%
	}
%>
<a href="student.html" class="btn btn-primary mt-3">Back to Student Login</a>
<a href="index.html" class="btn btn-secondary mt-3">Back to Home</a>
</body>
</html>

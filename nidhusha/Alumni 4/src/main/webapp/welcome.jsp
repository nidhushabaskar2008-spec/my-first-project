
<%@ page import="java.util.*" %>
<%@ page import="com.alumni.model.Alumni" %>

<!DOCTYPE html>
<html>
<head>
    <title>Alumni Details</title>
</head>
<body>

<h2>Welcome, <%= session.getAttribute("username") %>!</h2>

<h3>Alumni Management System</h3>

<table border="1" cellpadding="10">

<tr>
    <th>Username</th>
    <th>Email</th>
    <th>Batch</th>
    <th>Company</th>
    <th>City</th>
    <th>Mentoring</th>
</tr>

<%
List<Alumni> list =
    (List<Alumni>) request.getAttribute("alumniList");

if (list != null) {
    for (Alumni a : list) {
%>

<tr>
    <td><%= a.getUsername() %></td>
    <td><%= a.getEmail() %></td>
    <td><%= a.getBatch() %></td>
    <td><%= a.getCompany() %></td>
    <td><%= a.getCity() %></td>
    <td><%= a.getMentoring() %></td>
</tr>

<%
    }
}
%>

</table>

<br>

<a href="logout">Logout</a>

</body>
</html>

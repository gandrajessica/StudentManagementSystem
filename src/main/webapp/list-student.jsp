<%@ page import="java.util.*, com.nit.dto.Student" %>

<a href="add-student.jsp">Add New Student</a><br><br>

<table border="1">
<tr>
    <th>ID</th>
    <th>Name</th>
    <th>Email</th>
    <th>Branch</th>
    <th>Action</th>
</tr>

<%
List<Student> list = (List<Student>) request.getAttribute("list");
for(Student e : list) {
%>
<tr>
    <td><%=e.getId()%></td>
    <td><%=e.getName()%></td>
    <td><%=e.getEmail()%></td>
    <td><%=e.getBranch()%></td>
    <td>
        <a href="edit?id=<%=e.getId()%>">Edit</a> |
        <a href="delete?id=<%=e.getId()%>">Delete</a>
    </td>
</tr>
<% } %>
</table>
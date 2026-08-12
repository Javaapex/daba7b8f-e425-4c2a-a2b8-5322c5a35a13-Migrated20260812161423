<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="includes/header.jspf" %>
<h2>Employees</h2>
<table border="1" cellpadding="8"><tr><th>ID</th><th>Name</th><th>Role</th><th>Department</th><th>Email</th></tr>
<c:forEach var="employee" items="${employees}">
<tr><td>${employee.id}</td><td>${employee.name}</td><td>${employee.role}</td><td>${employee.department}</td><td>${employee.email}</td></tr>
</c:forEach></table>
<%@ include file="includes/footer.jspf" %>

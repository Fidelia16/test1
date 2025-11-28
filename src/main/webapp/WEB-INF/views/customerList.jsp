<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: Phu
  Date: 2025/11/08
  Time: 13:02
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>findAll</title>
</head>
<body>
<table>
    <thead>
    <tr>
        <th>STT</th>
        <th>Name</th>
        <th>Phone</th>
        <th>Gender</th>
        <th>Address</th>
        <th>Email</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach items="${customerList}" var="customer" varStatus="loop">
        <tr>
            <td>${loop.index + 1}</td>
            <td>${customer.name}</td>
            <td>${customer.phone}</td>
            <td>${customer.gender}</td>
            <td>${customer.address}</td>
            <td>${customer.email}</td>
        </tr>
    </c:forEach>
    </tbody>
</table></body>
</html>

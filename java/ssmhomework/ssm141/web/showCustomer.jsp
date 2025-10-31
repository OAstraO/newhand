<%--
  Created by IntelliJ IDEA.
  User: 1
  Date: 2024/12/5
  Time: 11:29
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<table border="1">
    <tr>
        <td>编号</td>
        <td>姓名</td>
        <td>职业</td>
        <td>电话</td>
    </tr>
    <tr>
        <td>${msg.id}</td>
        <td>${msg.username}</td>
        <td>${msg.jobs}</td>
        <td>${msg.phone}</td>
    </tr>
</table>
</body>
</html>

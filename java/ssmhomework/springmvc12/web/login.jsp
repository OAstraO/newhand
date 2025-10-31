<%--
  Created by IntelliJ IDEA.
  User: 1
  Date: 2024/11/7
  Time: 11:09
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<form action="checkUser" method="post">
    <p>学号：<input type="text" name="userid" id="userid">${msg}</p>
    <p>姓名：<input type="text" name="username" id="username"></p>
    <p><input type="submit" value="登录"></p>
</form>
</body>
</html>

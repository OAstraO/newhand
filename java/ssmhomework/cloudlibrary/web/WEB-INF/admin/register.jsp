<%--
  Created by IntelliJ IDEA.
  User: 1
  Date: 2025/1/1
  Time: 16:05
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>注册</title>
</head>
<body>
<h2>注册</h2>
<form action="register" method="post">
    用户名：<input type="text" name="username" placeholder="姓名全部拼音+@fvti.cn" required><br>
    密码：<input type="password" name="password" required><br>
    <input type="submit" value="注册">
</form>
</body>
</html>

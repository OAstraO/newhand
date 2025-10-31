<%--
  Created by IntelliJ IDEA.
  User: 1
  Date: 2024/11/25
  Time: 14:36
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
${msg}
<form action="/check" method="post">
    <p>用户名：<input type="text" name="username"></p>
    <p>密&nbsp;&nbsp;&nbsp;码：<input type="password" name="password"></p>
    <input type="submit"value="登录">
</form>
</body>
</html>

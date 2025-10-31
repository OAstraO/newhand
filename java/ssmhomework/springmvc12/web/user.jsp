<%--
  Created by IntelliJ IDEA.
  User: 1
  Date: 2024/11/14
  Time: 10:55
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<form action="/saveDate" method="post">
    请选择你的小组成员：
    <table border="1" width="20%">
        <tr>
            <td>选择</td>
            <td>姓名</td>
        </tr>
        <tr>
            <td><input type="checkbox" name="ids" value="202312046503301"></td>
            <td>林珑</td>
        </tr>
        <tr>
            <td><input type="checkbox" name="ids" value="202312046503302"></td>
            <td>杨君翰</td>
        </tr>
        <tr>
            <td><input type="checkbox" name="ids" value="202312046503303"></td>
            <td>郑晓婷</td>
        </tr>
        <tr>
            <td><input type="checkbox" name="ids" value="202312046503304"></td>
            <td>王垚岳</td>
        </tr>
        <tr>
            <td><input type="checkbox" name="ids" value="202312046503305"></td>
            <td>周肖肖</td>
        </tr>
        <tr>
            <td><input type="checkbox" name="ids" value="202312046503306"></td>
            <td>刘善圆</td>
        </tr>
    </table>
    <input type="submit" value="保存">
</form>
</body>
</html>

<%--
  Created by IntelliJ IDEA.
  User: 1
  Date: 2024/11/28
  Time: 16:04
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
    <script>
        function check(){
            var username=document.getElementById("username").value;
            var filename=document.getElementById("uploadfile").value;
            // alert(username+filename);
            if(username==null){
                alert("请输入用户名");
                return false;
            }else {
                if (filename==""){
                    alert("请选择文件");
                    return  false;
                }
            }
            return true;
        }
    </script>
</head>
<body>
<form action="/up" method="post" enctype="multipart/form-data" onsubmit="return check()">
    <p>用户名:<input type="text" name="username" id="username"></p>
    <p>请选择文件：<input type="file" name="uploadfile" id="uploadfile"></p>
    <p><input type="submit" value="上传"></p>
</form>
</body>
</html>

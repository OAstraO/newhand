<%--
  Created by IntelliJ IDEA.
  User: 1
  Date: 2024/11/14
  Time: 11:35
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
    <script type="text/javascript" src="${pageContext.request.contextPath}/js/jquery-1.11.3.min.js"></script>
    <%--在xml配置文件下写--%>
    <script type="text/javascript">
        function testJson(){
            // 取值
            var username=$("#username").val();
            var password=$("#password").val();
            // alert(username+password);
            // 准备调用jqureg中的ajax，异步提交的方法，不刷新页面后台提交
            $.ajax({
                url:"${pageContext.request.contextPath}/testJson",
                type:"post",
                data:JSON.stringify({username:username,password:password}),
                contentType:"application/json;charset=UTF-8",
                dataType:"json",
                success:function(data){
                    if(data != null){
                        alert("从服务器返回的用户名是"+username+"密码是"+password+"电话号码是"+data.phone);
                    }
                }
            });
        }
    </script>
</head>
<body>
<form >
    <p>用户名：<input type="text" name="username" id="username"></p>
    <p>密&ensp;&ensp;码：<input type="password" id="password"></p>
    <p><input type="button" value="提交json数据" onclick="testJson()"></p>
</form>
</body>
</html>

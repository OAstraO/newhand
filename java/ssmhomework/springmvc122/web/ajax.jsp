<%--
  Created by IntelliJ IDEA.
  User: 1
  Date: 2024/11/18
  Time: 14:46
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
    <script type="text/javascript" src="${pageContext.request.contextPath}/js/jquery-1.11.3.min.js"></script>
  <script type="text/javascript">
    function doRequest(){
      var userid=$("#tx1").val();
      // alert(userid)
      $.ajax({
        url:"${pageContext.request.contextPath}/transName",
        type:"post",
        data:JSON.stringify({userid:userid}),
        contentType:"application/json;charset=UTF-8",
        dataType:"json",
        success:function(data){
          if(data != null){
            $("#tx2").val(data.username);
          }
        }
      });
    }
  </script>

</head>
<body>
<h1>请输入你的学号和姓名</h1>
学号：<input type="text" id="tx1" onblur="doRequest()">
姓名<input type="text" id="tx2">
<input type="button" value="提交">
</body>
</html>

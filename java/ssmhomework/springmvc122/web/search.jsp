<%--
  Created by IntelliJ IDEA.
  User: 1
  Date: 2024/11/18
  Time: 15:17
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
    <script type="text/javascript" src="${pageContext.request.contextPath}/js/jquery-1.11.3.min.js"></script>
    <script type="text/javascript">
      function search(){
        // $("id名")用来聚焦到某一个表单元素 val()用于取值
        // 通过这步进行绑定与取值
        var id=$("#number").val();
        // alert(id)
        $.ajax({
          url:"${pageContext.request.contextPath}/user/"+id,
          type:"GET",
          dataType:"json",
          success:function (data){
            if(data.username !=null){
              alert("你要查询的用户是"+data.username);
            }else {
              alert("没有找到id为"+id+"的用户");
            }
          }
        });
      }
    </script>
</head>
<body>
<form>
  编号：<input type="text" id="number">
  <input type="button" value="搜索" onclick="search()">
</form>
</body>
</html>

<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<link rel="stylesheet" href="<c:url value="/resources/vendor/bootstrap-4.3.1-dist/css/bootstrap.min.css"/>" media="all"/>
<link rel="stylesheet" href="<c:url value="/resources/vendor/fontawesome-free-5.8.1-web/css/all.css"/>" media="all"/>
<script type="text/javascript" src="<c:url value="/resources/vendor/jquery/jquery-3.3.1.js"/>"></script>
<script type="text/javascript" src="<c:url value="/resources/vendor/popper.js/popper.min.js"/>"></script>
<script type="text/javascript" src="<c:url value="/resources/vendor/bootstrap-4.3.1-dist/js/bootstrap.min.js"/>"></script>
<title>酒店房间管理系统-新建管理员</title>
<script type="text/javascript">
 
    function checkPwd(){
    	
    	var pwd = document.forms[0].userPwd.value;
    	var pwd2 = document.forms[0].userPwdConfirm.value;
    	
    	if(pwd && pwd2){
    		if(pwd==pwd2)
    	      document.getElementById("regStuBtn").disabled=false;		
    		else
    		  document.getElementById("regStuBtn").disabled=true;		
    	}
    	else
    		document.getElementById("regStuBtn").disabled=true;	
    	
    }

</script>
</head>
<body>
    <%@ include file="/WEB-INF/views/common/menubar.jsp"%>
    <nav aria-label="breadcrumb">
		  <ol class="breadcrumb" style="border-radius:0em">
		    <li class="breadcrumb-item">首页</li>
		    <li class="breadcrumb-item">系统管理</li>
		    <li class="breadcrumb-item active">新增管理员</li>
		  </ol>
	</nav>
	<div class="container-fluid">
	   <div class="row">
	      <div class="col-12 col-md-6">
	          <form action="<c:url value="/users"/>" method="post">
				  <div class="form-group">
				    <label>管理员编号</label>
				    <input name="userNo" type="text" class="form-control" placeholder="请输入管理员编号" size="6">
				  </div>
				  <div class="form-group">
				    <label>管理员密码</label>
				    <input name="userPwd" type="password" class="form-control" placeholder="请输入管理员密码" size="6">
				  </div>				  
				  <div class="form-group">
				    <label>密码确认</label>
				    <input name="userPwdConfirm" type="password" class="form-control" placeholder="请二次确认管理员密码" size="6" onchange="checkPwd()">
				  </div>
				  <div class="form-group">
				    <label>真实姓名</label>
				    <input name="userName" type="text" class="form-control" placeholder="请输入管理员真实姓名">
				  </div>
			      <input id="regStuBtn" type="submit" class="btn btn-primary" value="登记管理员" disabled>				  	            
	          </form>
	      </div>
	   </div>
	</div>
	<%@ include file="/WEB-INF/views/common/footer.jsp" %>	    
</body>
</html>
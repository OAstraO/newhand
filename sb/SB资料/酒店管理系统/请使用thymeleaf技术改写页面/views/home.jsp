<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="utf-8"> 
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">

<link rel="stylesheet" href="<c:url value="/resources/vendor/bootstrap-4.3.1-dist/css/bootstrap.min.css"/>" media="all"/>
<link rel="stylesheet" href="<c:url value="/resources/vendor/fontawesome-free-5.8.1-web/css/all.css"/>" media="all"/>

<script type="text/javascript" src="<c:url value="/resources/vendor/jquery/jquery-3.3.1.js"/>"></script>
<script type="text/javascript" src="<c:url value="/resources/vendor/popper.js/popper.min.js"/>"></script>
<script type="text/javascript" src="<c:url value="/resources/vendor/bootstrap-4.3.1-dist/js/bootstrap.min.js"/>"></script>
  
<title>酒店房间管理系统</title>
</head>
<body>
    <%@ include file="/WEB-INF/views/common/menubar.jsp"%>
     <div class="container my-2">
       <div class="row py-5">
		<div class="jumbotron">
		  <h1 class="display-4">欢迎来到ABC酒店管理</h1>
		  <p class="lead">This is a simple hero unit, a simple jumbotron-style component for calling extra attention to featured content or information.</p>
		  <hr class="my-4">
		  <a class="btn btn-primary btn-lg col-md-3 mx-2" href='<c:url value="/hotels"/>'>分店管理</a>
		  <a class="btn btn-success btn-lg col-md-3 mx-2" href="#" role="button">员工管理</a>
		  <a class="btn btn-info btn-lg col-md-3 mx-2" href='<c:url value="/rooms"/>'>房间管理</a>
		</div>       
       </div>
    </div>  
   <jsp:include page="/WEB-INF/views/common/footer.jsp"></jsp:include>	
</body>
</html>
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
<title>酒店房间管理系统-管理员列表</title>
<script type="text/javascript">

    function updateUser(userNo){
    	location.href="/hotelsys/users/"+userNo;
    }

</script>
</head>
<body>
    <form action="#" method="post">
      <input type="hidden" name="_method" value="DELETE"/>
    </form>
    <%@ include file="/WEB-INF/views/common/menubar.jsp"%>
    <nav aria-label="breadcrumb">
		  <ol class="breadcrumb" style="border-radius:0em">
		    <li class="breadcrumb-item">首页</li>
		    <li class="breadcrumb-item">系统维护</li>
		    <li class="breadcrumb-item active">管理员列表</li>
		  </ol>
	</nav>
	<div class="container-fluid">
	   <div class="row">
	      <c:if test="${not empty aaa}">
	      <div class="alert alert-danger col-12" role="alert">
			 ${alertMsg}
		  </div>
		  </c:if>
	      <table class="table">
			  <thead>
			    <tr>
			      <th scope="col">管理员编号</th>
			      <th scope="col">真实姓名</th>
			      <th scope="col">操作</th>
			    </tr>
			  </thead>
			  <tbody>
			    <c:forEach var="user" items="${users}">
			    <tr>
			     <td>${user.userNo}</td>
			     <td>${user.userName}</td>
			     <td>
			        <button class="btn btn-primary btn-sm" onclick="updateUser('${user.userNo}');">修改</button>
			        <button class="btn btn-danger btn-sm" onclick="showRemoveModal(${hotel.hotelId},'${hotel.hotelName}');">删除</button>
			     </td>    
			    </tr>
			    </c:forEach>
			  </tbody>
		 </table>
	   </div>
	</div> 
	<%@ include file="/WEB-INF/views/common/remove-modal-dialog.jsp" %>	
	<%@ include file="/WEB-INF/views/common/alert-modal-dialog.jsp" %>
	<%@ include file="/WEB-INF/views/common/footer.jsp" %>	
	
	<c:if test="${not empty alertMsg}">
	<script type="text/javascript">
	    $("#alertMsg").text("${alertMsg}");
	    $("#alertModal").modal('show');
	</script>
	</c:if>
		     
</body>
</html>
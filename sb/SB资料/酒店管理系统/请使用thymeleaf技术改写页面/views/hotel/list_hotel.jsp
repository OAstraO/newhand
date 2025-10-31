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
<title>酒店房间管理系统-新分店登记</title>
<script type="text/javascript">

    /*
    function removeHotel(hotelId,hotelName){
    	if(confirm("您确认要删除分店["+hotelName+"]信息吗?")){
    		document.forms[0].action="<c:url value="/hotels"/>"+"/"+hotelId;
    		document.forms[0].submit();
    	}
    }
    */
    
    var removedHotelId;
    
    function showRemoveModal(hotelId,hotelName){
    	removedHotelId=hotelId;
    	$("#promptMsg").text("您确认要删除分店["+hotelName+"]信息吗?");
    	$("#removeBtn").on("click",removeHotel);
    	$('#removeModal').modal('show');
    }
    
    function removeHotel(){
    	document.forms[0].action="<c:url value="/hotels"/>"+"/"+removedHotelId;
    	document.forms[0].submit();
    } 
    
    function updateHotel(hotelId){
    	location.href="<c:url value="/hotels/"/>"+hotelId;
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
		    <li class="breadcrumb-item">分店管理</li>
		    <li class="breadcrumb-item active">分店列表</li>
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
			      <th scope="col">序号</th>
			      <th scope="col">分店名称</th>
			      <th scope="col">分店地址</th>
			      <th scope="col">分店电话</th>
			      <th scope="col">房间总数</th>
			      <th scope="col">操作</th>
			    </tr>
			  </thead>
			  <tbody>
			    <c:forEach var="hotel" items="${hotelList}">
			    <tr>
			     <td>${hotel.hotelId}</td>
			     <td>
			      <img style="margin-bottom:2px;" width="140" height="100" 
			           src="<c:url value="/hotels/"/>${hotel.hotelId}/pic"/><br/>
			      ${hotel.hotelName}
			     </td>
			     <td>${hotel.hotelAddr}</td>
			     <td>${hotel.hotelPhone}</td>
			     <td>${hotel.hotelRoomCount}</td>
			     <td>
			        <button class="btn btn-primary btn-sm" onclick="updateHotel(${hotel.hotelId});">修改</button>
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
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
</head>
<body>
    <%@ include file="/WEB-INF/views/common/menubar.jsp"%>
    <nav aria-label="breadcrumb">
		  <ol class="breadcrumb" style="border-radius:0em">
		    <li class="breadcrumb-item">首页</li>
		    <li class="breadcrumb-item">房间管理</li>
		    <li class="breadcrumb-item active">新增房间</li>
		  </ol>
	</nav>
	<div class="container-fluid">
	   <div class="row">
	      <div class="col-12 col-md-8">
	          <form name="roomFrm" action="<c:url value="/rooms"/>" method="post">
			          <div class="form-group">
					    <label>房间编号</label>
					    <input type="text" class="form-control" placeholder="请输入房间的编号" name="roomNo" length="30" value="${room.roomNo}">
					  </div>
					  <div class="form-group">
					    <label for="exampleFormControlSelect1">所属分店</label>
					    <select class="form-control" id="exampleFormControlSelect1" name="hotel.hotelId">
					      <option value="">-请选择-</option>
					      <c:forEach var="hotel" items="${hotelList}">					        
					        <option value="${hotel.hotelId}" <c:if test="${hotel.hotelId==room.hotel.hotelId}">selected</c:if>>${hotel.hotelName}</option>			          
					      </c:forEach>
					    </select>
					  </div>					  
					  <div class="form-group">
					    <label>房间类型</label><br>
					    <div class="form-check form-check-inline">			      
						  <input class="form-check-input" type="radio" name="roomType" value="a" <c:if test="${room.roomType=='a'}">checked</c:if>>
						  <label class="form-check-label" for="inlineRadio1">单人间</label>
						</div>
					    <div class="form-check form-check-inline">
						  <input class="form-check-input" type="radio" name="roomType" value="b" <c:if test="${room.roomType=='b'}">checked</c:if>>
						  <label class="form-check-label" for="inlineRadio1">双人间</label>
						</div>
					    <div class="form-check form-check-inline">
						  <input class="form-check-input" type="radio" name="roomType" value="c" <c:if test="${room.roomType=='c'}">checked</c:if>>
						  <label class="form-check-label" for="inlineRadio1">三人间</label>
						</div>
					    <div class="form-check form-check-inline">
						  <input class="form-check-input" type="radio" name="roomType" value="d" <c:if test="${room.roomType=='d'}">checked</c:if>>
						  <label class="form-check-label" for="inlineRadio1">贵宾套房</label>
						</div>				
					    <div class="form-check form-check-inline">
						  <input class="form-check-input" type="radio" name="roomType" value="e" <c:if test="${room.roomType=='e'}">checked</c:if>>
						  <label class="form-check-label" for="inlineRadio1">豪华商务房</label>
						</div>																
					  </div>
					  <div class="form-group">
						<label for="hotelPhoto">屋内设施	</label><br>
						<div class="form-check form-check-inline">
						  <input class="form-check-input" type="checkbox" name="roomEquip" value="a"
						  <c:forEach var="equip" items="${room.roomEquip}">
						     <c:if test="${equip=='a'}">checked</c:if>
						   </c:forEach>
						  >
						  <label class="form-check-label" for="inlineCheckbox1">大屏液晶</label>
						</div>
						<div class="form-check form-check-inline">
						  <input class="form-check-input" type="checkbox" name="roomEquip" value="b"
						  <c:forEach var="equip" items="${room.roomEquip}">
						     <c:if test="${equip=='b'}">checked</c:if>
						   </c:forEach>
						  >
						  <label class="form-check-label" for="inlineCheckbox1">中央空调</label>
						</div>
						<div class="form-check form-check-inline">
						  <input class="form-check-input" type="checkbox" name="roomEquip" value="c"
						  <c:forEach var="equip" items="${room.roomEquip}">
						     <c:if test="${equip=='c'}">checked</c:if>
						   </c:forEach>
						  >
						  <label class="form-check-label" for="inlineCheckbox1">高级卫浴</label>
						</div>
						<div class="form-check form-check-inline">
						  <input class="form-check-input" type="checkbox" name="roomEquip" value="d"
						  <c:forEach var="equip" items="${room.roomEquip}">
						     <c:if test="${equip=='d'}">checked</c:if>
						   </c:forEach>
						  >
						  <label class="form-check-label" for="inlineCheckbox1">互联网接入</label>
						</div>
						<div class="form-check form-check-inline">
						  <input class="form-check-input" type="checkbox" name="roomEquip" value="e"
						  <c:forEach var="equip" items="${room.roomEquip}">
						     <c:if test="${equip=='e'}">checked</c:if>
						   </c:forEach>
						  >
						  <label class="form-check-label" for="inlineCheckbox1">冲浪浴缸</label>
						</div>
						<div class="form-check form-check-inline">
						  <input class="form-check-input" type="checkbox" name="roomEquip" value="f"
						  <c:forEach var="equip" items="${room.roomEquip}">
						     <c:if test="${equip=='f'}">checked</c:if>
						   </c:forEach>
						  >
						  <label class="form-check-label" for="inlineCheckbox1">卫星电视</label>
						</div>
						<div class="form-check form-check-inline">
						  <input class="form-check-input" type="checkbox" name="roomEquip" value="g"
						  <c:forEach var="equip" items="${room.roomEquip}">
						     <c:if test="${equip=='g'}">checked</c:if>
						   </c:forEach>
						  >
						  <label class="form-check-label" for="inlineCheckbox1">冰箱</label>
						</div>																												
					  </div>
					  <div class="form-group">
					    <label for="exampleFormControlSelect1">房间状态</label>
					    <select class="form-control" id="exampleFormControlSelect1" name="roomStatus">
					      <option value="">-请选择-</option>
					      <option value="a" <c:if test="${room.roomStatus=='a'}">selected</c:if>>空置房间</option>
					      <option value="b" <c:if test="${room.roomStatus=='b'}">selected</c:if>>已预订</option>
					      <option value="c" <c:if test="${room.roomStatus=='c'}">selected</c:if>>退房保洁中</option>
					      <option value="d" <c:if test="${room.roomStatus=='d'}">selected</c:if>>整理维修</option>
					      <option value="e" <c:if test="${room.roomStatus=='e'}">selected</c:if>>已入住</option>
					      <option value="f" <c:if test="${room.roomStatus=='f'}">selected</c:if>>未保洁</option>
					    </select>
					  </div>
					  <div class="form-group">
					    <label>备注说明</label>
					    <textarea name="roomMemo" rows="3" cols="50" class="form-control" placeholder="说明房间额外信息">${room.roomMemo}</textarea>
					  </div>
					  <button type="submit" class="btn btn-primary">新建房间</button>				  			  				  				  
	          </form>
	      </div>
	   </div>
	</div>
	
	<%@include file="/WEB-INF/views/common/alert-modal-dialog.jsp"%>
	<%@ include file="/WEB-INF/views/common/footer.jsp" %>	
	
	<script type="text/javascript">
	
	  <c:if test="${empty errMsg}">
	    function initFrm(){
	    	var frm = document.forms['roomFrm'];
	    	//初始化房间类型
	    	frm.roomType[1].checked=true;
	    	//初始化屋内设施
	    	frm.roomEquip[0].checked=true;
	    	frm.roomEquip[1].checked=true;
	    	frm.roomEquip[2].checked=true;
	    	//初始化房间状态
	    	frm.roomStatus.options[1].selected=true;
	    }
	    
	    initFrm();
	  </c:if>
	  
	  <c:if test="${not empty errMsg}">
	     $("#alertMsg").text('${errMsg}');
	     $("#alertModal").modal('show');
	  </c:if>
	</script>  	
	
	  
</body>
</html>
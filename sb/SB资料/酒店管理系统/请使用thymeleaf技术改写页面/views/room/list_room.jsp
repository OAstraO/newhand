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
<title>酒店房间管理系统-房间列表</title>
<script type="text/javascript">

    /*
    function removeHotel(hotelId,hotelName){
    	if(confirm("您确认要删除分店["+hotelName+"]信息吗?")){
    		document.forms[0].action="<c:url value="/hotels"/>"+"/"+hotelId;
    		document.forms[0].submit();
    	}
    }
    
    var removedHotelId;
    
    function showRemoveModal(hotelId,hotelName){
    	removedHotelId=hotelId;
    	$("#promptMsg").text("您确认要删除分店["+hotelName+"]信息吗?");
    	$("#removeBtn").on("click",removeHotel);
    	$('#removeModal').modal('show');
    }
    
    */
    
    var removedRoomId;
    
    function showRemoveModal(hotelName,roomNo,roomId){
    	removedRoomId=roomId;
    	$("#promptMsg").text("您确认要删除["+hotelName+"-"+roomNo+"房]的信息吗?");
    	$("#removeBtn").on("click",removeRoom);
    	$('#removeModal').modal('show');
    }
    
    function removeRoom(){
    	document.forms[0].action="<c:url value="/rooms"/>"+"/"+removedRoomId;
    	document.forms[0].submit();
    } 
    
    function updateRoom(roomId){
    	location.href="<c:url value="/rooms/"/>"+roomId;
    }
    
    function doQuery(pageNo){
 	   
    	
	    if(pageNo<1 || pageNo>${page.totalPageNum})
        {
           alert('页号超出范围，有效范围：[1-${page.totalPageNum}]!');
           $('#pageNo').select();
           return;
        }
        else{
	         document.forms["qryFrm"].pageNo.value=pageNo;
	         document.forms["qryFrm"].submit();
	    }
	    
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
		    <li class="breadcrumb-item">房间管理</li>
		    <li class="breadcrumb-item active">房间列表</li>
		  </ol>
	</nav>
	<div class="container-fluid">
	   <div class="row">
          <div class="col-12">
             <form name="qryFrm" action="<c:url value="/rooms"/>" method="get">
                <input type="hidden" name="pageNo" value="1"/>
                <div class="form-row">
                    <div class="form-group col-md-3">
                           <select name="qryHotelNo" class="form-control">
                              <option value="">-请选择所属分店-</option>
                              <c:forEach var="hotel" items="${hotelList}">                              
                              <option value="${hotel.hotelId}" <c:if test="${hotel.hotelId==param.qryHotelNo}">selected</c:if>>${hotel.hotelName}</option>
                              </c:forEach>
			               </select>                            
                    </div>
                     <div class="form-group col-md-3">
                           <select name="qryRoomType" class="form-control">
                              <option value="">-请选择房间类型-</option>
                              <option value="a" <c:if test="${param.qryRoomType=='a'}">selected</c:if>>单人间</option>
                              <option value="b" <c:if test="${param.qryRoomType=='b'}">selected</c:if>>双人间</option>
                              <option value="c" <c:if test="${param.qryRoomType=='c'}">selected</c:if>>三人间</option>
                              <option value="d" <c:if test="${param.qryRoomType=='d'}">selected</c:if>>贵宾套房</option>
                              <option value="e" <c:if test="${param.qryRoomType=='e'}">selected</c:if>>豪华商务房</option>
			               </select>                            
                     </div>
                     <div class="form-group col-md-3">
                           <select name="qryRoomStatus" class="form-control">
                              <option value="">-请选择房间状态-</option>
                              <option value="a" <c:if test="${param.qryRoomStatus=='a'}">selected</c:if>>空置房间</option>
                              <option value="b" <c:if test="${param.qryRoomStatus=='b'}">selected</c:if>>已预订</option>
                              <option value="c" <c:if test="${param.qryRoomStatus=='c'}">selected</c:if>>退房保洁中</option>
                              <option value="d" <c:if test="${param.qryRoomStatus=='d'}">selected</c:if>>整理维修</option>
                              <option value="e" <c:if test="${param.qryRoomStatus=='e'}">selected</c:if>>已入住</option>
                              <option value="f" <c:if test="${param.qryRoomStatus=='f'}">selected</c:if>>未保洁</option>
			               </select>                            
                      </div>
                     <div class="form-group col-md-3">
                          <button class="btn btn-primary"> 查询房间 </button>
                     </div>                                                                                 
                </div>
             </form>
          </div>
       </div>
	   <div class="row">
	      <c:if test="${empty page.pageContent}">
			 <div class="alert alert-primary col-6 offset-3 text-center my-3" role="alert">
			  <div class="my-2">没有符合查询要求的酒店房间信息被找到!</div>
			 </div>
	      </c:if>
	      <c:if test="${not empty page.pageContent}">
	      <table class="table">
			  <thead>
			    <tr>
			      <th scope="col">序号</th>
			      <th scope="col">房号</th>
			      <th scope="col">所属分店</th>
			      <th scope="col">房间类型</th>
			      <th scope="col">屋内设施</th>
			      <th scope="col">房间状态</th>
			      <th scope="col">操作</th>
			    </tr>
			  </thead>
			  <tbody>
			    <c:forEach var="room" items="${page.pageContent}">
			    <tr>
			     <td>${room.roomId}</td>
			     <td>${room.roomNo}</td>
			     <td>${room.hotel.hotelName}</td>
			     <td>
			       <c:if test="${room.roomType=='a'}">单人间</c:if>
			       <c:if test="${room.roomType=='b'}">双人间</c:if>
			       <c:if test="${room.roomType=='c'}">三人间</c:if>
			       <c:if test="${room.roomType=='d'}">贵宾套房</c:if>
			       <c:if test="${room.roomType=='e'}">豪华商务房</c:if>
			     </td>
			     <td>
			       <c:forEach var="equip" items="${room.roomEquip}">
				       <c:if test="${equip=='a'}">大屏液晶&nbsp;</c:if>
				       <c:if test="${equip=='b'}">中央空调&nbsp;</c:if>
				       <c:if test="${equip=='c'}">高级卫浴&nbsp;</c:if>
				       <c:if test="${equip=='d'}">互联网接入&nbsp;</c:if>
				       <c:if test="${equip=='e'}">冲浪浴缸&nbsp;</c:if>
				       <c:if test="${equip=='f'}">卫星电视&nbsp;</c:if>
				       <c:if test="${equip=='g'}">冰箱&nbsp;</c:if>				          
			       </c:forEach>
			     </td>
			     <td>
			       <c:if test="${room.roomStatus=='a'}">空置房间</c:if>
			       <c:if test="${room.roomStatus=='b'}">已预订</c:if>
			       <c:if test="${room.roomStatus=='c'}">退房保洁中</c:if>
			       <c:if test="${room.roomStatus=='d'}">整理维修</c:if>
			       <c:if test="${room.roomStatus=='e'}">已入住</c:if>
			       <c:if test="${room.roomStatus=='f'}">未保洁</c:if>
			     </td>
			     <td>
			        <button class="btn btn-primary btn-sm" onclick="updateRoom(${room.roomId});">修改</button>
			        <button class="btn btn-danger btn-sm" onclick="showRemoveModal('${room.hotel.hotelName}',${room.roomNo},${room.roomId});">删除</button>
			     </td>    
			    </tr>
			    </c:forEach>
			  </tbody>
		 </table>
           <div class="col-12 text-right">
		            共${page.totalRecNum}条, 当前显示${page.startIndex+1}-${page.endIndex}条, 第${page.pageNo}/${page.totalPageNum}页
		            |
		           <c:if test="${page.pageNo>1}">
		             <button class="btn btn-sm btn-outline-info" onclick="doQuery(1)">首页</button>&nbsp;
		           </c:if>
		           <c:if test="${page.prePage}">
		             <button class="btn btn-sm btn-outline-info" onclick="doQuery(${page.pageNo-1})">上一页</button>&nbsp;
		           </c:if>
		           <c:if test="${page.nextPage}">
		             <button class="btn btn-sm btn-outline-info" onclick="doQuery(${page.pageNo+1})">下一页</button>&nbsp;
		           </c:if>
		           <c:if test="${page.pageNo!=page.totalPageNum}">
		             <button class="btn btn-sm btn-outline-info" onclick="doQuery(${page.totalPageNum})">末页</button>&nbsp;
		           </c:if>
		           |
		                      到<input type="text" class="text-center" id="pageNo" size=4 style="text-align:right;" onkeypress="onlynumber();"/> 页
		           <button class="btn btn-sm btn-success" onclick="doQuery(parseInt($('#pageNo').val()));"> 跳 转 </button>	
	        </div>		 
		 </c:if>
	   </div>
	</div>
	<%@ include file="/WEB-INF/views/common/footer.jsp" %>	
	<%@ include file="/WEB-INF/views/common/remove-modal-dialog.jsp" %>		   
</body>
</html>
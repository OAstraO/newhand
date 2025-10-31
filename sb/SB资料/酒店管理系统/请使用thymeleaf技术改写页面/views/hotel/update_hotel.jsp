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
<title>酒店房间管理系统-分店修改</title>
<script type="text/javascript">

function previewImage(file){

        var img = document.getElementById('picImg');
					
		if (file.files && file.files[0]) 			
		{		
		   
		   //准备一个文件读取器对象，并告诉它文件读取完毕之后要做什么。
		   var reader = new FileReader();			  
		   //成功读取了图片信息后，把读取结果赋予 	
		   
		   //FileReader.readAsDataURL()
           //开始读取指定的Blob中的内容。一旦完成，result属性中将包含一个data: URL格式的字符串以表示所读取文件的内容。			   		
		   reader.onload = function(evt){
		    img.src= evt.target.result;
		    console.log("read ok! img src get value!"+evt.target.result);
		   }
		
		   console.log("start to read!")
		   reader.readAsDataURL(file.files[0]);
		
		}
	    else{
	       img.src="<c:url value="/resources/pics/no-pic.jpg"/>";
	      // alert("no upload file!");
	    }
		
  } 

</script>
</head>
<body>
    <%@ include file="/WEB-INF/views/common/menubar.jsp"%>
    <nav aria-label="breadcrumb">
		  <ol class="breadcrumb" style="border-radius:0em">
		    <li class="breadcrumb-item">首页</li>
		    <li class="breadcrumb-item">分店管理</li>
		    <li class="breadcrumb-item active">修改分店</li>
		  </ol>
	</nav>
	<div class="container-fluid">
	   <div class="row">
	      <div class="col-12 col-md-6">
	          <form action="<c:url value="/hotels/"/>${hotel.hotelId}" method="post" enctype="multipart/form-data">
	              <input type="hidden" name="_method" value="PUT"/>
	              <input type="hidden" name="hotelRoomCount" value="${hotel.hotelRoomCount}"/>
				  <div class="form-group">
				    <label>分店名称</label>
				    <input name="hotelName" class="form-control" placeholder="请输入分店名称信息" value="${hotel.hotelName}">
				  </div>
			      <div class="form-group">
			        <label>分店照片</label><br>			        
			        <img id="picImg" src="<c:url value="/hotels/"/>${hotel.hotelId}/pic" width="200" height="130" class="py-1"><br>
			        <input type="file" name="hotelpic" class="form-control-file" onchange="previewImage(this)">
			      </div>				  
			      <div class="form-group">
			        <label for="hotelAddr">分店地址</label>
			        <input name="hotelAddr" class="form-control" placeholder="请输入分店地址信息" value="${hotel.hotelAddr}">
			      </div>
			      <div class="form-group">
			        <label for="hotelPhone">联络电话</label>		
			        <input name="hotelPhone" class="form-control" placeholder="请输入分店座机或手机联络信息" value="${hotel.hotelPhone}">
			      </div>
			      <input type="submit" class="btn btn-primary" value="修改分店">				  	            
	          </form>
	      </div>
	   </div>
	</div>
	<%@ include file="/WEB-INF/views/common/footer.jsp" %>	    
</body>
</html>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

    <nav class="navbar navbar-expand-md navbar-light bg-light">
       <a class="navbar-brand" href="#"><b>酒店房间管理系统</b></a>
       <button class="navbar-toggler" type="button" data-toggle="collapse" data-target="#navbarSupportedContent" aria-controls="navbarSupportedContent" aria-expanded="false" aria-label="Toggle navigation">
		    <span class="navbar-toggler-icon"></span>
	   </button> 
	   <div class="collapse navbar-collapse" id="navbarSupportedContent">
	        <ul class="navbar-nav mr-auto">
		      <li class="nav-item active">
		        <a class="nav-link" href="<c:url value="/main"/>">首页</a>
		      </li>
              <li class="nav-item dropdown">
		        <a class="nav-link dropdown-toggle" href="#" id="navbarDropdown" role="button" data-toggle="dropdown" aria-haspopup="true" aria-expanded="false">
		                       分店管理
		        </a>
		        <div class="dropdown-menu" aria-labelledby="navbarDropdown">          		          
		          <a class="dropdown-item" href='<c:url value="/hotels/input"/>'>新开分店</a>		
		          <a class="dropdown-item" href='<c:url value="/hotels"/>'>分店列表</a>		
		        </div>
		      </li>
		      <li class="nav-item dropdown">
		        <a class="nav-link dropdown-toggle" href="#" id="navbarDropdown" role="button" data-toggle="dropdown" aria-haspopup="true" aria-expanded="false">
		                      房间管理
		        </a>
		        <div class="dropdown-menu" aria-labelledby="navbarDropdown">
		          <a class="dropdown-item" href="<c:url value="/rooms/input"/>">房间登记</a>
		          <a class="dropdown-item" href="<c:url value="/rooms"/>">房间列表</a>
		        </div>
		      </li>
		      <li class="nav-item dropdown">
		        <a class="nav-link dropdown-toggle" href="#" id="navbarDropdown" role="button" data-toggle="dropdown" aria-haspopup="true" aria-expanded="false">
		                        系统维护           
		        </a>
		        <div class="dropdown-menu" aria-labelledby="navbarDropdown">
		          <a class="dropdown-item" href="<c:url value="/users/input"/>">操作员登记</a>
		          <a class="dropdown-item" href="<c:url value="/users"/>">操作员管理</a>
		        </div>
		      </li>		      		      		      	        
	        </ul>
            <ul class="navbar-nav ml-auto">
		       <li class="nav-item">
		           <a class="nav-link">
		             <i class="fas fa-user" style="color:deeppink"></i> ${loginedUser.userName}
		           </a>
		       </li>
               <li class="nav-item">
		        <a class="nav-link" href="javascript:showLogoutDlg('${loginedUser.userName}');">退出系统</a>
		      </li>		       
		    </ul>	        
	   </div>
    </nav>
    
    <div class="modal fade" id="logoutModal" tabindex="-1" role="dialog">
	  <div class="modal-dialog" role="document">
	    <div class="modal-content">
	      <div class="modal-header">
	        <h5 class="modal-title">操作提示</h5>
	        <button type="button" class="close" data-dismiss="modal" aria-label="Close">
	          <span aria-hidden="true">&times;</span>
	        </button>
	      </div>
	      <div class="modal-body">
	        <p id="logoutMsg"></p>
	      </div>
	      <div class="modal-footer">
	        <button type="button" class="btn btn-secondary" data-dismiss="modal">取消操作</button>
	        <button type="button" id="removeBtn" class="btn btn-primary" onclick="exitSys()">退出系统</button>
	      </div>
	    </div>
	  </div>
	</div>
	
	<script type="text/javascript">
	   
	   function showLogoutDlg(userName){
		   
		   $("#logoutMsg").text("尊敬的用户["+userName+"],您确认要退出系统吗?");
		   $("#logoutModal").modal('show');
		   
	   }
	   
	   function exitSys(){
		   location.href="<c:url value="/logout"/>";
	   }
	
    </script>
    
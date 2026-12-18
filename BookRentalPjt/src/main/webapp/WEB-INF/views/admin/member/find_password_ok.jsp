<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
    
<link href="<c:url value='/resources/css/admin/find_password_result.css'/>" rel="stylesheet" type="text/css">


<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">

<jsp:include page="../../include/title.jsp" />

</head>
<body>
	
	<jsp:include page="../../include/header.jsp"></jsp:include>
	
	<jsp:include page="../include/nav.jsp"></jsp:include>
	
	
	
	<section>
		<div id="section_wrap">
			<div class="word">
				<h3>새 비밀번호가 이메일로 전송됐습니다</h3>
			</div>
		 	
			<div class="others">
				<a href="<c:url value='/admin/member/loginForm'/>">login</a>
			</div>
			
		</div>
	</section>
	
	
	
	<jsp:include page="../../include/footer.jsp"></jsp:include>
	
</body>
</html>
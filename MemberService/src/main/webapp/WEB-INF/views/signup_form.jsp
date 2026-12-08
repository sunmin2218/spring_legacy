<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

	<h3>this page 사인업</h3>
	
	<form action="/ex/signUpConfirm" method="get">
	
		ID: <input type="text" name="m_id"> <br>
		PW: <input type="password" name="m_pw"> <br>
		MAIL: <input type="text" name="m_mail"> <br>
		PHONE: <input type="text" name="m_phone"> <br>
		<input type="submit" value="SIGN UP">
		
	</form>

</body>
</html>
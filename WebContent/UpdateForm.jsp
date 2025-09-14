<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>    
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>

	<script src="./js/my.js" type="text/javascript"></script>
	<link rel="stylesheet" type="text/css" href="./css/my.css"/>

<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Insert title here</title>
</head>
<body>
	<center>
	<h1>수정화면</h1>
	<table width="500">
		<tr>
			<td align="right"><a href="BookList.do">[뒤로가기]</a></td>
		</tr>
	</table>
	
	<form action="Update.do" name="update_form" method="post" onsubmit="return validUpdate()">
		<input type="hidden" name="code" value="${code}"> 
		<table border="1" width="500">
			<tr>
				<td>코드</td><td><c:out value="${code}"/></td>
			</tr>
			<tr>
				<td>제목</td><td><input type="text" name="title" value="<c:out value="${title}"/>"></td>
			</tr>
			<tr>
				<td>저자</td><td><input type="text" name="writer" value="${writer}"></td>
			</tr>
			<tr>
				<td>핸드폰번호</td><td><input type="text" name="tel" value="${tel}"></td>
			</tr>
			<tr>
				<td>이메일</td><td><input type="text" name="email" value="${email}"></td>
			</tr>
			<tr>
				<td>가격</td>
				<td>
					<input type="text" name="price" value="${price}"/>

				</td>
			</tr>
			<tr>
				<td colspan="2">&nbsp;</td>
			</tr>
			<tr>
				<td colspan="2" align="center"><input type="submit" value="완료"></td>
			</tr>
		</center>	
		</table>
	
	</form>
	
</body>
</html>
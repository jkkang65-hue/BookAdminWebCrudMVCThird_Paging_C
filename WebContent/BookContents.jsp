<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
    
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
	<link rel="stylesheet" type="text/css" href="./css/my.css"/>
	
	<script src="./js/my.js" type="text/javascript"></script>

<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Insert title here</title>
</head>
<body>
<center>
	<h1>수정화면</h1>
	
	<table border="0" width="500">
		<tr>
			<td align="left"><a href="BookList.do">[목록]</a></td>
			<td align="right"><a href="BookList.do">[뒤로가기]</a></td>
		</tr>
	</table>
	
	<form name="form" method="post">
		<input type="hidden" name="code" value="<c:out value="${code}"/>">	
		<table border="1" width="500">
			<tr>
				<td align="center">코드</td><td><c:out value="${code}"/></td>
			</tr>
			<tr>
				<td align="center">제목</td><td><c:out value="${title}"/></td>
			</tr>
			<tr>
				<td align="center">저자</td><td><c:out value="${writer}"/></td>
			</tr>
			<tr>
				<td align="center">핸드폰번호</td><td><c:out value="${tel}"/></td>
			</tr>
			<tr>
				<td align="center">이메일</td><td><c:out value="${email}"/></td>
			</tr>
			<tr>
				<td align="center">가격</td>
				<td>
					<fmt:formatNumber value="${price}" pattern="#,###"/>
				</td>
			</tr>
			<tr>
				<td colspan="2">&nbsp;</td>
			</tr>
			<tr>
				<td colspan="2" align="center">
					<input type="submit" value="수정" onclick="myUpdate()">
					<input type="submit" value="삭제" onclick="myDel()">
				</td>
			</tr>
			
		</table>
	</form>
</center>	
</body>
</html>
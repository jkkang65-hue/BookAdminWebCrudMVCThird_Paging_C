<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>

<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>

<link rel="stylesheet" type="text/css" href="./css/my.css"/>
<script src="./js/my.js" type="text/javascript"></script>


<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Insert title here</title>
</head>

<body>
<%-- 	noOfRecords = ${noOfRecords}<br> --%>
<%-- 	noOfPages = ${noOfPages}<br> --%>
<%-- 	recordsPerPage = ${recordsPerPage}<br> --%>
<%-- 	currentPage = ${currentPage}<br>	 --%>
recordsPerPage : ${paging.recordsPerPage}<br>
firstPageNo : ${paging.firstPageNo}<br>
prevPageNo : ${paging.prevPageNo}<br>
startPageNo : ${paging.startPageNo}<br>
currentPageNo : ${paging.currentPageNo}<br>
endPageNo : ${paging.endPageNo}<br>
nextPageNo : ${paging.nextPageNo}<br>
finalPageNo : ${paging.finalPageNo}<br>
numberOfRecords : ${paging.numberOfRecords}<br>
<%-- sizeOfPage : ${paging.sizeOfPage}<br> --%>

						
 
	<center>
	<h1>책목록</h1>
	
	<table border="0" width="800">
		<tr>
			<td align="right"><a href="insert_form.html">[입력] 총 ${paging.numberOfRecords}개</a></td>
<%-- 				<td align="right"><a href="insert_form.html">[입력] 총 <%= request.getParameter("total") %>개</a></td> --%>
		</tr>
	</table>
	
	
	<form method="post">
		<table border="1" align="center" width="800">
			<tr>
				<td align="center">코드</td>
				<td align="center">제목</td>
				<td align="center">저자</td>
				<td align="center">핸드폰번호</td>
				<td align="center">이메일</td>
				<td align="center">가격</td>
			</tr>
<!-- 			items : Collection 객체(List, ArrayList) var : 사용할 변수명  -->
<!-- 			begin : 시작 index, 정의되지 않을경우 0 end : 종료 index, 정의되지 않을경우 items 크기 - 1 -->
<!-- 			step : 반복할때 이동할 index 갯수 varStatus : 반복상태를 알 수 있는 변수 -->
			<c:forEach items="${bookList}" var="book" >
			<tr>
				<td align="center"><c:out value="${book.code}"/></td>
				<td align="center"><a href="BookContents.do?code=${book.code}"><c:out value="${book.title}"/></a></td>
				<td align="center"><c:out value="${book.writer}"/></td>
				<td align="center"><c:out value="${book.tel}"/></td>
				<td align="center"><c:out value="${book.email}"/></td>
				<td align="right"><fmt:formatNumber value="${book.price}" pattern="#,###"/></td>
			</tr>
			</c:forEach>
		</table>
<!-- 		paging -->
<!-- 		<table border="0"  width="800"> -->
<!-- 			<tr> -->
<!-- 				<td colspan="4" align="right"> -->
<%-- 					<c:if test="${paging.currentPageNo != 1}"> --%>
<!-- 						<a href=BookList.do?currentPages=${paging.currentPageNo-1}>[Prev]</a> -->
<%-- 					</c:if> --%>
<%-- 					<c:if test="${paging.currentPageNo < paging.sizeOfPage}"> --%>
<!-- 						<a href=BookList.do?currentPages=${paging.currentPageNo+1}>[Next] -->
<%-- 					</c:if> --%>
					
					
<!-- 				</td> -->
<!-- 			</tr> -->
<!-- 		</table> -->


<!-- Paging -->
<table border='0' width='650'>
	<tr>
		<td align='right'>
			<jsp:include page="paging.jsp" flush="true">
				<jsp:param name="recordsPerPage" value="${paging.recordsPerPage}" />
				<jsp:param name="sortItem" value="${sortItem}" />
				<jsp:param name="sortMethod" value="${sortMethod}" />
				<jsp:param name="cri" value="${cri}" />
				
			    <jsp:param name="firstPageNo" value="${paging.firstPageNo}" />
			    <jsp:param name="prevPageNo" value="${paging.prevPageNo}" />
			    <jsp:param name="startPageNo" value="${paging.startPageNo}" />
			    <jsp:param name="currentPageNo" value="${paging.currentPageNo}" />
			    <jsp:param name="endPageNo" value="${paging.endPageNo}" />
			    <jsp:param name="nextPageNo" value="${paging.nextPageNo}" />
			    <jsp:param name="finalPageNo" value="${paging.finalPageNo}" />
			</jsp:include>
		</td>
	</tr>
</table>



<!-- 		<table border="0"  width="800"> -->
<!-- 			<tr> -->
<!-- 				<td colspan="4" align="right"> -->
<%-- 					<c:if test="${currentPage!=1}"> --%>
<!-- 					<a href=personServlet.do?pages=${currentPage-1}&lines=${recordsPerPage}>[Prev]</a> -->
<%-- 					</c:if> --%>
<%-- 					<c:if test="${currentPage < noOfPages}"> --%>
<!-- 					<a href=personServlet.do?pages=${currentPage+1}&lines=${recordsPerPage}>[Next]</a> -->
<%-- 					</c:if> --%>
<!-- 				</td> -->
<!-- 			</tr> -->
<!-- 		</table> -->
	</form>
	</center>
	
	

	
 
</body>
</html>
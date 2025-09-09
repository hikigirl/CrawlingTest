<%@page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
	<meta charset="UTF-8">
	<title>Insert title here</title>
	<link rel="stylesheet" href="http://bit.ly/3WJ5ilK" />
	<style>
		
	</style>
</head>
<body class="w2000">
	<h1>무비 차트 <small>크롤링</small></h1>
	
	<%-- ${list} --%>
	<table>
		<tr>
			<th>포스터</th>
			<th>영화명</th>
			<th>개봉일</th>
			<th>감독</th>
			<th>배우</th>
		</tr>
		<c:forEach items = "${list}" var="dto">
		<tr>
			<td><img src="${dto.poster}" style="width: 150px;" /></td>
			<td>${dto.title}</td>
			<td>${dto.date}</td>
			<td>${dto.director}</td>
			<td>${dto.actor}</td>
		</tr>
		</c:forEach>
	</table>
	
	<script src="https://code.jquery.com/jquery-3.7.1.js"></script>
	<script src="https://bit.ly/4cMuheh"></script>
	<script>
		
	</script>
</body>
</html>
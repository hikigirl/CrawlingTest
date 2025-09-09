<%@page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
	<meta charset="UTF-8">
	<title>ex04</title>
	<link rel="stylesheet" href="http://bit.ly/3WJ5ilK" />
	<style>
		
	</style>
</head>
<body>
	<!-- ex04.jsp -->
	<h1>주소록</h1>
	<ul id="list1">
		<li><span>홍길동</span><span>(서울시)</span></li>
		<li><span>아무개</span><span>(인천시)</span></li>
		<li><span>강아지</span><span>(대구시)</span></li>
		<li><span>고양이</span><span>(광주시)</span></li>
		<li><span>병아리</span><span>(제주시)</span></li>
	</ul>
	
	<h2>동적컨텐츠(CSR, Client Side Rendering)</h2>
	<div>자바스크립트를 사용해서 출력한 목록</div>
	<div> - 소스 보기에서는 보이지 않는다. 크롤링 불가능</div>
	<ul id="list2"></ul>
	
	<h2>동적컨텐츠(SSR, Server Side Rendering)</h2>
	<div>서블릿과 JSP를 사용해서 출력한 목록</div>
	<div> - 소스 보기에서 보인다. 크롤링 가능</div>
	<ul id="list3">
		<c:forEach items="${list}" var="map">
		<li><span>${map.name}</span><span>(${map.address})</span></li>
		</c:forEach>
	</ul>
	
	<hr />
	<h2>셀레니움</h2>
	<div>
		<div><input type="text" id="txt1" /></div>
		<div><button id="btn1" type="button">버튼</button></div>
	</div>
	
	<script src="https://code.jquery.com/jquery-3.7.1.js"></script>
	<script src="https://bit.ly/4cMuheh"></script>
	<script>
		$('#btn1').click(() => {
			alert();
		});
	
		const list = [
			{
				name: '사자',
				address: '부천시'
			},
			{
				name: '호랑이',
				address: '과천시'
			},
			{
				name: '타조',
				address: '성남시'
			},
			{
				name: '뱀',
				address: '안산'
			},
			{
				name: '이구아나',
				address: '군포'
			}
		];
		
		$(list).each((index, item) => {
			$('#list2').append(`
				<li>
					<span>\${item.name}</span>
					<span>(\${item.address})</span>
				</li>`);
			
		});
		
	</script>
</body>
</html>
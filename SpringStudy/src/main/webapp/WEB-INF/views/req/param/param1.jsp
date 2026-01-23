<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h1>param1</h1>
	
	<div>
		<form action="/request03/param2" method="post">
			<input type="text" name="name"><br>
			<input type="text" name="count"><br>
			<button type="submit">전송</button>
		</form>
	</div>
	
	<div>
<!-- 		localhost:8080는 생략(localhost:8080에서 버튼을 눌러 이동하기에 필요없) -->
<!-- 			생략기능으로 하면 사이트 이름이 바뀌어도 전부 안바꿔도 되어서 좋다 -->
		<a href=/request03/param2?name=abc&count=123>param2로 요청이동</a>
	</div>
</body>
</html>
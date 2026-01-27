<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%><%
	String mesg = "";
    String err = request.getParameter("errType");
    if (err != null) {
    	switch(err){
    		case "1": mesg = "帳號重複!";
    		break;
    		case "2": mesg = "帳號新增失敗，請確認輸入資料!";
    		break;
    		case "3": mesg = "伺服器忙碌，請稍後再試!";
    		break;
    	}
    }
%>
<!DOCTYPE html>
<html>
	<head>
		<meta charset="UTF-8">
		<title>Insert title here</title>
		<script type="text/javascript">
			function checkForm() {
				return true;
			}
		</script>
	</head>
	<body>
		<div><%= mesg %></div>
		<form action="Register" method="post" onsubmit="return checkForm()">
			Email: <input name="email" type="email"><br>
			Password: <input name="passwd" type="password"><br>
			Name: <input name="name"><br>
			<input type="submit" value="Register"><br>
		</form>
		<h1 ></h1>
		
	</body>
</html>
<%@page import="java.util.*"%><%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%><%
	String method = request.getMethod();
	Locale locale = request.getLocale();
	String DC = request.getLocale().getDisplayCountry();
	ServletContext SCT = request.getServletContext();
	ServletConnection SCN = request.getServletConnection();
	
	Object Class = request.getClass();
	
	System.out.println(SCN);
%><!DOCTYPE html>
<html>
	<head>
		<meta charset="UTF-8">
		<title>Insert title here</title>
	</head>
	<body>
		Method : ${pageContext.request.method } <br>
		Locale : ${pageContext.request.locale } <br>
		DisplayCountry : ${pageContext.request.locale.displayCountry } <br>
	</body>
</html>
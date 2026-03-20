<%@page import="tw.brad.apis.*"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<%@ taglib uri="jakarta.tags.sql" prefix="sql" %>
<sql:query var="rs" dataSource="jdbc/mysql">
	SELECT * 
	FROM food
</sql:query>
<c:set var="rpp">10</c:set>
<c:set var="total">${rs.rowCount }</c:set>
<c:set var="totalPages">${BradUtils.calcPages(total, rpp) }</c:set>
<c:set var="page">${empty param.page?1:param.page }</c:set>
<c:set var="start">${(page - 1) * rpp }</c:set>
<c:set var="prev">${page == 1?1:page - 1 }</c:set>
<c:set var="next">${page == totalPages ? page : page + 1 }</c:set>

<!-- Copilot -->
<% /* 
<sql:query var="total" dataSource="jdbc/mysql">
    SELECT COUNT(*) AS cnt FROM food
</sql:query>
<c:set var="totalRows" value="${total.rows[0].cnt}" />
<c:set var="totalPages" value="${(totalRows + rpp - 1) / rpp}" />
<c:set var="totalPages" value="${totalPages - (totalPages % 1)}" />
<c:set var="page" value="${page - (page % 1)}" />

<c:set var="next" value="${page >= totalPages ? totalPages : page + 1}" />
*/ %>
<!-- Copilot -->

<sql:query var="rs" dataSource="jdbc/mysql">
	SELECT * 
	FROM food
	LIMIT ${start }, ${rpp }
</sql:query>

<!DOCTYPE html>
<html>
	<head>
		<meta charset="UTF-8">
		<title>Insert title here</title>
	</head>
	<body>
		<h1>Brad Big Company</h1>
		<hr>
		<a href="?page=${prev }">Prev</a> 
		| Page: <span>${page }</span> / <span>${totalPages}</span>
		|
		<a href="?page=${next}">Next</a>
		<hr>
		<table border="1" width="100%">
			<tr>
				<th>Id</th>
				<th>Name</th>
				<th>Tel</th>
			</tr>
			<c:forEach items="${rs.rows }" var="food">
				<tr>
					<td>${food.id }</td>
					<td>${food.name }</td>
					<td>${food.tel }</td>
				</tr>
			</c:forEach>
		</table>
	</body>
</html>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%
   String  title = "안녕하세요";
   String  name = "jsp입니다";
   int     age = 20;
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
   <h2><%=title %></h2>
   <p><%=name %></p>
   <p>저는 <%=age %>살입니다</p>
</body>
</html>
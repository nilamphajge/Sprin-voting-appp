<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Volting page</title>
</head>
<body>
<form:form action ="showHomePage" method="POST" modelAttribute="studentObje">
<label>Voting Name:</label>
<form:input  path= "studentName"/>  
<input type ="submit">
</form:form>
</body>
</html>
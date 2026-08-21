<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
  
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<h1 align="center"style="color: blue;">Please record your vote</h1>
<h2>vote for one of the  below candidate :</h2>
<br/>
<c:forEach  var= "candidate" items="${allCandidateData}">
 vote for :<a href="/submitVote/${candidate.candidateId}"> ${candidate.candidateName} </a>
  <br/>
</c:forEach>

</body>
</html>
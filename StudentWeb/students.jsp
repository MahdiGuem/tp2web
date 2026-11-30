<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%-- Tomcat 11 (Jakarta). On Tomcat 9 use uri="http://java.sun.com/jsp/jstl/core" --%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Students</title>
</head>
<body>
    <p>Student list</p>

    <p>Name (EL): ${param.name}</p>

    <c:if test="${empty param.name}">
        <p>No name provided.</p>
    </c:if>
    
    <c:if test="${not empty param.name}">
        <p>Hello, <c:out value="${param.name}" /></p>
    </c:if>

    <ul>
        <c:forEach var="i" begin="1" end="5">
            <li>${i}</li>
        </c:forEach>
    </ul>

    <c:set var="school" value="ISIMM" />
    <p>School: ${school}</p>
</body>
</html>

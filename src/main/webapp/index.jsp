<%-- 
    Document   : index
    Created on : Oct 27, 2026, 6:12:11 PM
    Author     : Isaac
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
        <title>Home</title>
    </head>
    <body>
        <div class="container-fluid container-md">
            <%@include file="header.jsp"%>
            
            <h2>Tanks:</h2>
            <c:if test="${tanks == null}">
                <a href="${pageContext.request.contextPath}/tanks">View Tanks</a>
            </c:if>
            <c:if test="${tanks != null}">
                <table class="table">
                    <thead>
                        <tr>
                            <th scope="col">Name</th>
                            <th scope="col">Country</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="tanks" items="${tanks}">

                            <tr>
                                <td>${tanks[0]}</td>
                                <td>${tanks[1]}</td>
                            </tr>

                        </c:forEach>
                    </tbody>
                </table>
            </c:if>
                    
            <%@include file="footer.jsp"%>
        </div>
    </body>
</html>

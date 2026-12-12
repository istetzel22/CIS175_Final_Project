<%-- 
    Document   : about
    Created on : Oct 27, 2026, 6:35:07 PM
    Author     : Isaac
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
        <title>About</title>
    </head>
    <body>
        <div class="container-fluid container-md">
            <%@include file="header.jsp"%>
            <h1>About</h1>
            <p>This Website is a database that stores information about military tanks. It has data about when the tank was created, what role it had, and how heavy it was to name a few. <br>
                This website allows you to search for your favorite tanks, and look up all the cool facts about them. You can also use save your favorite tank to find easier later by logging in with an account</p>
            <%@include file="footer.jsp"%>
        </div>
    </body>
    
</html>

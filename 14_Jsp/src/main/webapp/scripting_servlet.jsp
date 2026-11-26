<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>JSP Elements Demo</title>
</head>
<body>

    <h2>JSP Elements Demonstration</h2>

    <%-- ============================================
         1. DECLARATION TAG <%! %>
         Declares variables and methods at class level
    ============================================= --%>
    <%!
        // Class-level variable
        int visitCounter = 0;

        // Class-level method
        public String greet(String name) {
            return "Hello, " + name + "!";
        }
    %>

    <%-- ============================================
         2. SCRIPTLET TAG <% %>
         Executes Java code (runs inside _jspService)
    ============================================= --%>
    <%
        // Increment the counter
        visitCounter++;

        // Get the parameter sent from the servlet
        String user = (String) request.getAttribute("value");
        if (user == null) {
            user = "Guest";
        }

        // Some local variable
        String currentTime = new java.util.Date().toString();
    %>

    <h3>1. Scriptlet Output &lt;% %&gt;</h3>
    <p>Local variable from scriptlet: <b>currentTime = <%= currentTime %></b></p>
    <p>Visit counter (declaration variable) = <b><%= visitCounter %></b></p>

    <h3>2. Expression Output &lt;%= %&gt;</h3>
    <p>Expression printing greet(): <b><%= greet(user) %></b></p>
    <p>Expression printing visitCounter: <b><%= visitCounter %></b></p>

    <h3>3. Declaration &lt;%! %&gt;</h3>
    <p>The variable <code>visitCounter</code> and method <code>greet()</code>
       above are declared using <code>&lt;%! %&gt;</code>.</p>

    <%-- ============================================
         4. EXPRESSION LANGUAGE (EL) ${}
         Directly accesses request attribute "value"
    ============================================= --%>
    <h3>4. Expression Language (EL)</h3>
    <p>Request parameter received from Servlet: <b>${value}</b></p>
    <p>Using EL with implicit object: <b>${requestScope.value}</b></p>

    <hr/>
</body>
</html>
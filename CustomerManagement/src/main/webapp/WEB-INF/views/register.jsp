
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="form"
    uri="http://www.springframework.org/tags/form" %>

<!DOCTYPE html>
<html>
<head>
    <title>Customer Registration</title>
    <link rel="stylesheet"
      href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<nav class="navbar">
    <a class="brand"
       href="${pageContext.request.contextPath}/customers/list">
        CustomerHub
    </a>

    <div class="nav-links">
        <a href="${pageContext.request.contextPath}/customers/register">
            Register
        </a>

        <a href="${pageContext.request.contextPath}/customers/list">
            Customers
        </a>
    </div>
</nav>
<h2>Customer Registration</h2>

<form:form
    action="${pageContext.request.contextPath}/customers/save"
    method="post"
    modelAttribute="customer">

    <label>Name:</label>
    <form:input path="name" required="required"/>
    <br><br>

    <label>Email:</label>
    <form:input path="email" type="email"
                required="required"/>
    <br><br>

    <label>Phone:</label>
    <form:input path="phone"/>
    <br><br>

    <label>Address:</label>
    <form:textarea path="address"/>
    <br><br>

    <button type="submit">Register Customer</button>

</form:form>

<br>

<a href="${pageContext.request.contextPath}/customers/list">
    View All Customers
</a>

</body>
</html>


<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <title>Customer Management</title>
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
<h2>Customer Management System</h2>

<a href="${pageContext.request.contextPath}/customers/register">
    Add New Customer
</a>

<br><br>

<table border="1" cellpadding="10">

    <thead>
        <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Email</th>
            <th>Phone</th>
            <th>Address</th>
            <th>Actions</th>
        </tr>
    </thead>

    <tbody>

        <c:forEach var="customer" items="${customers}">

            <tr>

                <td><c:out value="${customer.id}"/></td>

                <td><c:out value="${customer.name}"/></td>

                <td><c:out value="${customer.email}"/></td>

                <td><c:out value="${customer.phone}"/></td>

                <td><c:out value="${customer.address}"/></td>

                <td>

                    <a href="${pageContext.request.contextPath}/customers/edit/${customer.id}">
                        Edit
                    </a>

                    |

                    <form
                        action="${pageContext.request.contextPath}/customers/delete/${customer.id}"
                        method="post"
                        style="display:inline">

                        <button type="submit"
                            onclick="return confirm('Are you sure you want to delete this customer?')">

                            Delete

                        </button>

                    </form>

                </td>

            </tr>

        </c:forEach>

        <c:if test="${empty customers}">
            <tr>
                <td colspan="6">No customers found.</td>
            </tr>
        </c:if>

    </tbody>

</table>

<br>

<a href="${pageContext.request.contextPath}/customers/register">
    Back to Registration
</a>

</body>
</html>

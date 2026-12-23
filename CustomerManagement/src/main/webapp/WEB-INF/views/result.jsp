<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Customer Registration Success</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">

    <style>
        .success-card {
            max-width: 650px;
            margin: 45px auto;
            text-align: center;
        }

        .success-icon {
            margin: 0 auto 20px;
            font-size: 35px;
            font-weight: bold;
        }

        .success-title {
            color: #15803d;
            font-size: 25px;
            margin-bottom: 8px;
        }

        .success-subtitle {
            color: #64748b;
            font-size: 14px;
            margin-bottom: 30px;
        }

        .details-heading {
            text-align: left;
            font-size: 17px;
            margin: 25px 0 10px;
        }

        .details-table {
            width: 100%;
            text-align: left;
            border-collapse: collapse;
        }

        .details-table th {
            width: 35%;
            color: #64748b;
            background: #f8fafc;
        }

        .details-table td {
            color: #172033;
            font-weight: 500;
            white-space: normal;
            overflow-wrap: anywhere;
        }

        .success-actions {
            display: flex;
            justify-content: center;
            gap: 12px;
            flex-wrap: wrap;
            margin-top: 28px;
        }
    </style>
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

<div class="container">

    <div class="card success-card">

        <div class="success-icon">
            &#10003;
        </div>

        <h1 class="success-title">
            Customer Registered Successfully!
        </h1>

        <p class="success-subtitle">
            Your customer information has been saved successfully.
        </p>

        <h3 class="details-heading">Customer Details</h3>

        <div class="table-wrapper">
            <table class="details-table">

                <tr>
                    <th>Customer ID</th>
                    <td><c:out value="${customer.id}"/></td>
                </tr>

                <tr>
                    <th>Full Name</th>
                    <td><c:out value="${customer.name}"/></td>
                </tr>

                <tr>
                    <th>Email Address</th>
                    <td><c:out value="${customer.email}"/></td>
                </tr>

                <tr>
                    <th>Phone Number</th>
                    <td><c:out value="${customer.phone}"/></td>
                </tr>

                <tr>
                    <th>Address</th>
                    <td><c:out value="${customer.address}"/></td>
                </tr>

            </table>
        </div>

        <div class="success-actions">

            <a class="btn"
               href="${pageContext.request.contextPath}/customers/list">
                View All Customers
            </a>

            <a class="btn btn-secondary"
               href="${pageContext.request.contextPath}/customers/register">
                + Add Another Customer
            </a>

        </div>

    </div>

</div>

<footer class="footer">
    CustomerHub | Customer Management System
</footer>

</body>
</html>


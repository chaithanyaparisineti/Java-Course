
<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html>
<head>

    <title>Registration Result</title>

    <style>
        body {
            font-family: Arial;
            background: #eef2f7;
        }

        .container {
            width: 450px;
            margin: 60px auto;
            padding: 25px;
            background: white;
            border-radius: 10px;
            box-shadow: 0 0 10px #ccc;
        }

        h2 {
            color: green;
            text-align: center;
        }

        p {
            padding: 8px;
            background: #f2f5f8;
        }

        a {
            display: block;
            text-align: center;
            background: #164b87;
            color: white;
            padding: 12px;
            text-decoration: none;
        }
    </style>

</head>

<body>

<div class="container">

    <h2>Registration Successful!</h2>

    <p><b>Student ID:</b> ${student.id}</p>

    <p><b>Name:</b> ${student.name}</p>

    <p><b>Email:</b> ${student.email}</p>

    <p><b>Mobile:</b> ${student.mobile}</p>

    <p><b>Course:</b> ${student.course}</p>

    <p><b>Gender:</b> ${student.gender}</p>

    <a href="${pageContext.request.contextPath}/register">
        Register Another Student
    </a>

</div>

</body>
</html>


<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html>
<head>

    <title>Student Registration</title>

    <style>
        body {
            font-family: Arial;
            background: #eef2f7;
        }

        .container {
            width: 400px;
            margin: 60px auto;
            padding: 25px;
            background: white;
            border-radius: 10px;
            box-shadow: 0 0 10px #ccc;
        }

        h2 {
            text-align: center;
            color: #164b87;
        }

        input, select {
            width: 100%;
            padding: 10px;
            margin: 10px 0;
            box-sizing: border-box;
        }

        button {
            width: 100%;
            padding: 12px;
            background: #164b87;
            color: white;
            border: none;
            cursor: pointer;
        }
    </style>

</head>

<body>

<div class="container">

    <h2>Student Registration</h2>

    <form action="${pageContext.request.contextPath}/register" method="post">

        <label>Student ID</label>
        <input type="number" name="id" min="1" required>

        <label>Student Name</label>
        <input type="text" name="name" required>

        <label>Email</label>
        <input type="email" name="email" required>

        <label>Mobile Number</label>
        <input type="tel" name="mobile" pattern="[0-9]{10}" maxlength="10" minlength="10" title="Enter a 10-digit mobile number" required>

        <label>Course</label>
        <select name="course" required>
            <option value="">Select Course</option>
            <option value="Java Full Stack">Java Full Stack</option>
            <option value="Python">Python</option>
            <option value="Data Science">Data Science</option>
            <option value="Spring Boot">Spring Boot</option>
        </select>

        <label>Gender</label>
        <select name="gender" required>
            <option value="">Select Gender</option>
            <option value="Male">Male</option>
            <option value="Female">Female</option>
            <option value="Other">Other</option>
        </select>

        <button type="submit">Register Student</button>

    </form>

</div>

</body>
</html>

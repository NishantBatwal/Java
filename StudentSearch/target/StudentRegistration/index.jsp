
<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <title>Student Registration System</title>

    <meta charset="UTF-8">

    <style>
        body {
            font-family: Arial, sans-serif;
            background: #f2f4f7;
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
            margin: 0;
        }

        .container {
            background: white;
            padding: 40px;
            width: 350px;
            text-align: center;
            border-radius: 12px;
            box-shadow: 0 0 15px #ccc;
        }

        h1 {
            color: #2563eb;
        }

        p {
            color: #555;
        }

        a {
            display: block;
            padding: 13px;
            margin-top: 15px;
            background: #2563eb;
            color: white;
            text-decoration: none;
            border-radius: 6px;
        }

        a:hover {
            background: #1d4ed8;
        }
    </style>
</head>

<body>

    <div class="container">

        <h1>Student Registration</h1>

        <p>Welcome to the Academy Student Management System.</p>

        <a href="${pageContext.request.contextPath}/register.jsp">
            Register New Student
        </a>

        <a href="${pageContext.request.contextPath}/students">
            View All Students
        </a>

    </div>

</body>
</html>

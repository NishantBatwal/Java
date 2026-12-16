
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>

    <title>Student Registration</title>

    <style>

        body {
            font-family: Arial;
            background: #f2f4f7;
            margin: 0;
            padding: 40px;
        }

        .container {
            width: 400px;
            margin: auto;
            background: white;
            padding: 25px;
            border-radius: 10px;
            box-shadow: 0 0 10px #ccc;
        }

        h2 {
            text-align: center;
            color: #333;
        }

        label {
            display: block;
            margin-top: 10px;
        }

        input {
            width: 100%;
            padding: 11px;
            margin: 8px 0;
            box-sizing: border-box;
        }

        button {
            width: 100%;
            padding: 12px;
            background: #2563eb;
            color: white;
            border: none;
            cursor: pointer;
            border-radius: 5px;
        }

        button:hover {
            background: #1d4ed8;
        }

        .error {
            color: red;
            background: #ffe5e5;
            padding: 10px;
            margin-bottom: 10px;
        }

        a {
            display: block;
            text-align: center;
            margin-top: 15px;
        }

    </style>

</head>

<body>

<div class="container">

    <h2>Student Registration</h2>

    <c:if test="${not empty error}">
        <div class="error">
            <c:out value="${error}"/>
        </div>
    </c:if>

    <form action="${pageContext.request.contextPath}/register"
          method="post">

        <label>Full Name</label>

        <input type="text"
               name="fullname"
               placeholder="Enter Full Name"
               value="<c:out value='${fullname}'/>"
               required>

        <label>Email</label>

        <input type="email"
               name="email"
               placeholder="Enter Email"
               value="<c:out value='${email}'/>"
               required>

        <label>Age</label>

        <input type="number"
               name="age"
               placeholder="Enter Age"
               min="15"
               max="100"
               value="<c:out value='${age}'/>"
               required>

        <label>Course</label>

        <input type="text"
               name="course"
               placeholder="Enter Course"
               value="<c:out value='${course}'/>"
               required>

        <button type="submit">
            Register Student
        </button>

    </form>

    <a href="${pageContext.request.contextPath}/students">
        View All Students
    </a>

</div>

</body>
</html>

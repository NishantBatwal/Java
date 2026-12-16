<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>

    <title>Student List</title>

    <style>
        body {
            font-family: Arial;
            background: #f2f4f7;
            padding: 30px;
        }

        .container {
            width: 90%;
            margin: auto;
            background: white;
            padding: 25px;
            border-radius: 10px;
        }

        h2 {
            text-align: center;
        }

        table {
            width: 100%;
            border-collapse: collapse;
        }

        th, td {
            padding: 12px;
            border: 1px solid #ddd;
            text-align: left;
        }

        th {
            background: #2563eb;
            color: white;
        }

        tr:nth-child(even) {
            background: #f2f2f2;
        }

        a {
            display: inline-block;
            margin-bottom: 20px;
            padding: 10px;
            background: #2563eb;
            color: white;
            text-decoration: none;
            border-radius: 5px;
        }

        .success {
            color: green;
            margin-bottom: 15px;
        }
    </style>

</head>

<body>

<div class="container">

    <h2>Registered Students</h2>

    <c:if test="${param.registered == '1'}">
        <p class="success">
            Student registered successfully!
        </p>
    </c:if>

    <a href="${pageContext.request.contextPath}/register.jsp">
        Add New Student
    </a>

    <table>

        <tr>
            <th>Student ID</th>
            <th>Full Name</th>
            <th>Email</th>
            <th>Age</th>
            <th>Course</th>
        </tr>

        <c:forEach var="student" items="${students}">

            <tr>

                <td><c:out value="${student.studId}"/></td>

                <td><c:out value="${student.fullname}"/></td>

                <td><c:out value="${student.email}"/></td>

                <td><c:out value="${student.age}"/></td>

                <td><c:out value="${student.course}"/></td>

            </tr>

        </c:forEach>

        <c:if test="${empty students}">
            <tr>
                <td colspan="5" style="text-align:center;">
                    No student records found.
                </td>
            </tr>
        </c:if>

    </table>

</div>

</body>
</html>
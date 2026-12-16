
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <title>Student Records</title>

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
            box-shadow: 0 0 10px #ccc;
        }

        h2 {
            text-align: center;
            color: #333;
        }

        .search {
            display: flex;
            gap: 10px;
            margin-bottom: 20px;
        }

        input {
            flex: 1;
            padding: 12px;
            border: 1px solid #ccc;
            border-radius: 5px;
        }

        button {
            padding: 12px 25px;
            background: #2563eb;
            color: white;
            border: none;
            border-radius: 5px;
            cursor: pointer;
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
            background: #f2f4f7;
        }

        .message {
            padding: 12px;
            background: #dcfce7;
            color: #166534;
            margin-bottom: 15px;
        }

        .error {
            padding: 12px;
            background: #ffe5e5;
            color: red;
            margin-bottom: 15px;
        }

        a {
            display: inline-block;
            margin-top: 20px;
        }
    </style>
</head>

<body>

<div class="container">

    <h2>Registered Students</h2>

    <!-- SUCCESS MESSAGE -->
    <c:if test="${param.registered == '1'}">
        <div class="message">
            Student registered successfully!
        </div>
    </c:if>

    <!-- ERROR MESSAGE -->
    <c:if test="${not empty error}">
        <div class="error">
            <c:out value="${error}"/>
        </div>
    </c:if>

    <!-- SEARCH FORM -->
    <form action="${pageContext.request.contextPath}/students"
          method="get" class="search">

        <input type="text"
               name="keyword"
               placeholder="Search by name or course"
               value="<c:out value='${keyword}'/>">

        <button type="submit">Search</button>

    </form>

    <!-- STUDENT TABLE -->
    <table>

        <tr>
            <th>ID</th>
            <th>Full Name</th>
            <th>Email</th>
            <th>Age</th>
            <th>Course</th>
        </tr>

        <c:forEach var="student" items="${students}">

            <tr>

                <td>
                    <c:out value="${student.studId}"/>
                </td>

                <td>
                    <c:out value="${student.fullname}"/>
                </td>

                <td>
                    <c:out value="${student.email}"/>
                </td>

                <td>
                    <c:out value="${student.age}"/>
                </td>

                <td>
                    <c:out value="${student.course}"/>
                </td>

            </tr>

        </c:forEach>

        <!-- NO RECORDS MESSAGE -->
        <c:if test="${empty students}">
            <tr>
                <td colspan="5" style="text-align:center;">
                    No students found.
                </td>
            </tr>
        </c:if>

    </table>

    <a href="${pageContext.request.contextPath}/register">
        Register New Student
    </a>

</div>

</body>
</html>

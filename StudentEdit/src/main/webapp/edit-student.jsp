
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>

    <title>Edit Student</title>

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
            margin-top: 12px;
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
            border-radius: 5px;
            cursor: pointer;
            margin-top: 15px;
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

    <h2>Edit Student Details</h2>

    <!-- ERROR MESSAGE -->

    <c:if test="${not empty error}">
        <div class="error">
            <c:out value="${error}"/>
        </div>
    </c:if>

    <!-- EDIT FORM -->

    <form action="${pageContext.request.contextPath}/student-update"
          method="post">

        <input type="hidden"
               name="stud_id"
               value="<c:out value='${student.studId}'/>">

        <label>Full Name</label>

        <input type="text"
               name="fullname"
               value="<c:out value='${fullnameValue}'/>"
               required>

        <label>Email</label>

        <input type="email"
               name="email"
               value="<c:out value='${emailValue}'/>"
               required>

        <label>Age</label>

        <input type="number"
               name="age"
               min="15"
               max="100"
               value="<c:out value='${ageValue}'/>"
               required>

        <label>Course</label>

        <input type="text"
               name="course"
               value="<c:out value='${courseValue}'/>"
               required>

        <button type="submit">
            Update Student
        </button>

    </form>

    <a href="${pageContext.request.contextPath}/students">
        Back to Student List
    </a>

</div>

</body>
</html>


package com.academy;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet(urlPatterns = {
        "/register",
        "/students",
        "/student-form",
        "/student-update",
        "/student-delete"
})
public class StudentServlet extends HttpServlet {

    private final StudentDAO dao = new StudentDAO();

    // ==========================================
    // GET REQUESTS
    // ==========================================

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        String path = request.getServletPath();

        // OPEN REGISTRATION PAGE
        if (path.equals("/register")) {

            request.getRequestDispatcher("/register.jsp")
                    .forward(request, response);

            return;
        }

        // LOAD STUDENT FOR EDITING
        if (path.equals("/student-form")) {

            String idValue = request.getParameter("id");

            try {

                int id = Integer.parseInt(idValue);

                if (id <= 0) {
                    throw new NumberFormatException();
                }

                showEditForm(request, response, id,
                        null, null, null, null, null);

            } catch (NumberFormatException | NullPointerException e) {

                request.setAttribute("error", "Invalid student ID.");

                request.getRequestDispatcher("/students")
                        .forward(request, response);
            }

            return;
        }

        // DISPLAY AND SEARCH STUDENTS
        if (path.equals("/students")) {

            String keyword = request.getParameter("keyword");

            try {

                List<Student> students;

                if (keyword == null || keyword.trim().isEmpty()) {

                    keyword = "";
                    students = dao.getAllStudents();

                } else {

                    keyword = keyword.trim();
                    students = dao.searchStudents(keyword);
                }

                request.setAttribute("students", students);
                request.setAttribute("keyword", keyword);

                request.getRequestDispatcher("/students.jsp")
                        .forward(request, response);

            } catch (SQLException e) {

                getServletContext().log(
                        "Unable to fetch students", e);

                request.setAttribute("error",
                        "Unable to load student records.");

                request.getRequestDispatcher("/students.jsp")
                        .forward(request, response);
            }

            return;
        }

        super.doGet(request, response);
    }

    // ==========================================
    // POST REQUESTS
    // ==========================================

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String path = request.getServletPath();

        if (path.equals("/register")) {

            registerStudent(request, response);
            return;
        }

        if (path.equals("/student-update")) {

            updateStudent(request, response);
            return;
        }

        if (path.equals("/student-delete")) {

            deleteStudent(request, response);
            return;
        }

        response.sendError(HttpServletResponse.SC_NOT_FOUND);
    }

    // ==========================================
    // REGISTER STUDENT
    // ==========================================

    private void registerStudent(HttpServletRequest request,
                                 HttpServletResponse response)
                                 throws ServletException, IOException {

        String fullname = request.getParameter("fullname");
        String email = request.getParameter("email");
        String ageValue = request.getParameter("age");
        String course = request.getParameter("course");

        request.setAttribute("fullname", fullname);
        request.setAttribute("email", email);
        request.setAttribute("age", ageValue);
        request.setAttribute("course", course);

        // REQUIRED FIELD VALIDATION
        if (fullname == null || fullname.trim().isEmpty()
                || email == null || email.trim().isEmpty()
                || ageValue == null || ageValue.trim().isEmpty()
                || course == null || course.trim().isEmpty()) {

            showRegisterError(request, response,
                    "All fields are required.");
            return;
        }

        fullname = fullname.trim();
        email = email.trim();
        course = course.trim();

        // EMAIL VALIDATION
        if (!email.matches(
                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {

            showRegisterError(request, response,
                    "Please enter a valid email address.");
            return;
        }

        // AGE VALIDATION
        int age;

        try {

            age = Integer.parseInt(ageValue.trim());

        } catch (NumberFormatException e) {

            showRegisterError(request, response,
                    "Age must be a valid number.");
            return;
        }

        if (age < 15 || age > 100) {

            showRegisterError(request, response,
                    "Age must be between 15 and 100.");
            return;
        }

        // INSERT INTO DATABASE
        try {

            boolean inserted = dao.insertStudent(
                    fullname, email, age, course);

            if (inserted) {

                response.sendRedirect(
                        request.getContextPath()
                        + "/students?registered=1");

            } else {

                showRegisterError(request, response,
                        "Student registration was unsuccessful.");
            }

        } catch (SQLException e) {

            getServletContext().log(
                    "Student insertion failed", e);

            if ("23000".equals(e.getSQLState())
                    && e.getErrorCode() == 1062) {

                showRegisterError(request, response,
                        "This email address is already registered.");

            } else {

                showRegisterError(request, response,
                        "Database error: Student could not be registered.");
            }
        }
    }

    // ==========================================
    // UPDATE STUDENT
    // ==========================================

    private void updateStudent(HttpServletRequest request,
                               HttpServletResponse response)
                               throws ServletException, IOException {

        String idValue = request.getParameter("stud_id");
        String fullname = request.getParameter("fullname");
        String email = request.getParameter("email");
        String ageValue = request.getParameter("age");
        String course = request.getParameter("course");

        int id;

        // VALIDATE STUDENT ID
        try {

            id = Integer.parseInt(idValue);

            if (id <= 0) {
                throw new NumberFormatException();
            }

        } catch (NumberFormatException | NullPointerException e) {

            request.setAttribute("error", "Invalid student ID.");

            request.getRequestDispatcher("/students")
                    .forward(request, response);
            return;
        }

        // CHECK REQUIRED FIELDS
        if (fullname == null || fullname.trim().isEmpty()
                || email == null || email.trim().isEmpty()
                || ageValue == null || ageValue.trim().isEmpty()
                || course == null || course.trim().isEmpty()) {

            showEditForm(request, response, id,
                    "All fields are required.",
                    fullname, email, ageValue, course);
            return;
        }

        fullname = fullname.trim();
        email = email.trim();
        course = course.trim();

        // EMAIL VALIDATION
        if (!email.matches(
                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {

            showEditForm(request, response, id,
                    "Please enter a valid email address.",
                    fullname, email, ageValue, course);
            return;
        }

        // AGE VALIDATION
        int age;

        try {

            age = Integer.parseInt(ageValue.trim());

        } catch (NumberFormatException e) {

            showEditForm(request, response, id,
                    "Age must be a valid number.",
                    fullname, email, ageValue, course);
            return;
        }

        if (age < 15 || age > 100) {

            showEditForm(request, response, id,
                    "Age must be between 15 and 100.",
                    fullname, email, ageValue, course);
            return;
        }

        // UPDATE DATABASE
        try {

            // CHECK WHETHER STUDENT EXISTS
            Student existing = dao.getStudentById(id);

            if (existing == null) {

                request.setAttribute("error",
                        "Student ID " + id + " was not found.");

                request.getRequestDispatcher("/students")
                        .forward(request, response);
                return;
            }

            // UPDATE STUDENT DETAILS
            dao.updateStudent(
                    id, fullname, email, age, course);

            // REDIRECT AFTER SUCCESS
            // Also handles unchanged values.
            response.sendRedirect(
                    request.getContextPath()
                    + "/students?updated=1");

        } catch (SQLException e) {

            getServletContext().log(
                    "Student update failed", e);

            // DUPLICATE EMAIL ERROR
            if ("23000".equals(e.getSQLState())
                    && e.getErrorCode() == 1062) {

                showEditForm(request, response, id,
                        "This email address is already registered.",
                        fullname, email, ageValue, course);

            } else {

                showEditForm(request, response, id,
                        "Database error while updating student.",
                        fullname, email, ageValue, course);
            }
        }
    }

    // ==========================================
    // DELETE STUDENT
    // ==========================================

    
// ==========================================
// DELETE STUDENT
// ==========================================

private void deleteStudent(HttpServletRequest request,
                           HttpServletResponse response)
                           throws ServletException, IOException {

    String idValue = request.getParameter("stud_id");

    try {

        // Validate ID
        if (idValue == null || idValue.trim().isEmpty()) {
            throw new NumberFormatException();
        }

        int id = Integer.parseInt(idValue);

        if (id <= 0) {
            throw new NumberFormatException();
        }

        // Delete student from database
        boolean deleted = dao.deleteStudent(id);

        if (deleted) {

            response.sendRedirect(
                request.getContextPath() + "/students?deleted=1"
            );

        } else {

            request.setAttribute("error",
                    "Student ID " + id + " was not found.");

            request.getRequestDispatcher("/students")
                    .forward(request, response);
        }

    } catch (NumberFormatException e) {

        request.setAttribute("error", "Invalid student ID.");

        request.getRequestDispatcher("/students")
                .forward(request, response);

    } catch (SQLException e) {

        getServletContext().log("Student deletion failed", e);

        if ("23000".equals(e.getSQLState())
                && e.getErrorCode() == 1451) {

            request.setAttribute("error",
                "Cannot delete this student because fee payment records are linked to this student.");

        } else {

            request.setAttribute("error",
                    "Database error while deleting student.");
        }

        request.getRequestDispatcher("/students")
                .forward(request, response);
    }
}


    // ==========================================
    // LOAD EDIT FORM
    // ==========================================

    private void showEditForm(HttpServletRequest request,
                              HttpServletResponse response,
                              int id,
                              String error,
                              String fullname,
                              String email,
                              String age,
                              String course)
                              throws ServletException, IOException {

        try {

            Student student = dao.getStudentById(id);

            // CHECK STUDENT EXISTS
            if (student == null) {

                request.setAttribute("error",
                        "Student ID " + id + " was not found.");

                request.getRequestDispatcher("/students")
                        .forward(request, response);
                return;
            }

            request.setAttribute("student", student);
            request.setAttribute("error", error);

            // PRESERVE ENTERED VALUES
            request.setAttribute("fullnameValue",
                    fullname != null ? fullname : student.getFullname());

            request.setAttribute("emailValue",
                    email != null ? email : student.getEmail());

            request.setAttribute("ageValue",
                    age != null ? age : String.valueOf(student.getAge()));

            request.setAttribute("courseValue",
                    course != null ? course : student.getCourse());

            request.getRequestDispatcher("/edit-student.jsp")
                    .forward(request, response);

        } catch (SQLException e) {

            getServletContext().log(
                    "Unable to load edit form", e);

            request.setAttribute("error",
                    "Unable to load student details.");

            request.getRequestDispatcher("/students")
                    .forward(request, response);
        }
    }

    // ==========================================
    // REGISTRATION ERROR
    // ==========================================

    private void showRegisterError(HttpServletRequest request,
                                   HttpServletResponse response,
                                   String message)
                                   throws ServletException, IOException {

        request.setAttribute("error", message);

        request.getRequestDispatcher("/register.jsp")
                .forward(request, response);
    }
}

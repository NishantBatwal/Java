
package com.academy;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet(urlPatterns = {"/register", "/students"})
public class StudentServlet extends HttpServlet {

    private StudentDAO dao = new StudentDAO();

    // DISPLAY AND SEARCH STUDENTS
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        String keyword = request.getParameter("keyword");

        try {

            List<Student> students;

            // Empty search = display all students
            if (keyword == null || keyword.trim().isEmpty()) {

                students = dao.getAllStudents();
                keyword = "";

            } else {

                keyword = keyword.trim();
                students = dao.searchStudents(keyword);
            }

            request.setAttribute("students", students);
            request.setAttribute("keyword", keyword);

            request.getRequestDispatcher("/students.jsp")
                   .forward(request, response);

        } catch (SQLException e) {

            getServletContext().log("Unable to fetch students", e);

            request.setAttribute("error",
                    "Unable to load student records.");

            request.getRequestDispatcher("/students.jsp")
                   .forward(request, response);
        }
    }

    // REGISTER STUDENT
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String fullname = request.getParameter("fullname");
        String email = request.getParameter("email");
        String ageValue = request.getParameter("age");
        String course = request.getParameter("course");

        request.setAttribute("fullname", fullname);
        request.setAttribute("email", email);
        request.setAttribute("age", ageValue);
        request.setAttribute("course", course);

        if (fullname == null || fullname.trim().isEmpty()
                || email == null || email.trim().isEmpty()
                || ageValue == null || ageValue.trim().isEmpty()
                || course == null || course.trim().isEmpty()) {

            showError(request, response, "All fields are required.");
            return;
        }

        fullname = fullname.trim();
        email = email.trim();
        course = course.trim();

        if (!email.matches(
                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {

            showError(request, response,
                    "Please enter a valid email address.");
            return;
        }

        int age;

        try {
            age = Integer.parseInt(ageValue.trim());

        } catch (NumberFormatException e) {

            showError(request, response,
                    "Age must be a valid number.");
            return;
        }

        if (age < 15 || age > 100) {

            showError(request, response,
                    "Age must be between 15 and 100.");
            return;
        }

        try {

            boolean inserted = dao.insertStudent(
                    fullname, email, age, course);

            if (inserted) {

                response.sendRedirect(
                    request.getContextPath() + "/students?registered=1"
                );

            } else {

                showError(request, response,
                        "Student registration was unsuccessful.");
            }

        } catch (SQLException e) {

            getServletContext().log("Student insertion failed", e);

            showError(request, response,
                    "Database error: Student could not be registered.");
        }
    }

    // DISPLAY ERROR
    private void showError(HttpServletRequest request,
                           HttpServletResponse response,
                           String message)
                           throws ServletException, IOException {

        request.setAttribute("error", message);

        request.getRequestDispatcher("/register.jsp")
               .forward(request, response);
    }
}

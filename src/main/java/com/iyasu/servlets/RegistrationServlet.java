
package com.iyasu.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/registration")
public class RegistrationServlet extends HttpServlet {


    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        String name = request.getParameter("name");
        String password = request.getParameter("password");
        String gender = request.getParameter("gender");
        String[] courses = request.getParameterValues("courses");
        String comment = request.getParameter("comment");

        PrintWriter out = response.getWriter();

        out.println("<html><body>");
        out.println("<h1>Registration Details (GET)</h1>");

        out.println("<p>Name: " + name + "</p>");
        out.println("<p>Password: " + password + "</p>");
        out.println("<p>Gender: " + gender + "</p>");

        out.println("<p>Courses:</p>");

        if (courses != null) {
            for (String course : courses) {
                out.println("<p>" + course + "</p>");
            }
        } else {
            out.println("<p>No courses selected</p>");
        }

        out.println("<p>Comment: " + comment + "</p>");
        out.println("</body></html>");
    }


    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        String name = request.getParameter("name");
        String password = request.getParameter("password");
        String gender = request.getParameter("gender");
        String[] courses = request.getParameterValues("courses");
        String comment = request.getParameter("comment");

        PrintWriter out = response.getWriter();

        out.println("<html><body>");
        out.println("<h1>Registration Details</h1>");

        out.println("<p>Name: " + name + "</p>");
        out.println("<p>Password: " + password + "</p>");
        out.println("<p>Gender: " + gender + "</p>");

        out.println("<p>Courses:</p>");

        if (courses != null) {
            for (String course : courses) {
                out.println("<p>" + course + "</p>");
            }
        } else {
            out.println("<p>No courses selected</p>");
        }

        out.println("<p>Comment: " + comment + "</p>");

        out.println("</body></html>");
    }
}

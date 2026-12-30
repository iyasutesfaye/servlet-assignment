package com.iyasu.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        // Check for empty fields
        if (username == null || username.trim().isEmpty()
                || password == null || password.isEmpty()) {

            showError(response, "Username and password are required.");
            return;
        }

        // Check minimum password length
        if (password.length() < 8) {
            showError(response, "Password must contain at least 8 characters.");
            return;
        }

        // Demonstration credentials (not real authentication)
        if (!username.equals("student")
                || !password.equals("student123")) {

            showError(response, "Invalid username or password.");
            return;
        }

        // Create a session after successful login
        HttpSession session = request.getSession();
        session.setAttribute("username", username);

        response.sendRedirect("welcome");
    }

    private void showError(HttpServletResponse response, String message)
            throws IOException {

        PrintWriter out = response.getWriter();

        out.println("<html><body>");
        out.println("<h2>Login Failed</h2>");
        out.println("<p>" + message + "</p>");
        out.println("<a href='login/login.html'>Try Again</a>");
        out.println("</body></html>");
    }
}
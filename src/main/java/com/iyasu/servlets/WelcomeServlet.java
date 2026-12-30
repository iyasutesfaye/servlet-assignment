package com.iyasu.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/welcome")
public class WelcomeServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        // Check whether a session already exists
        HttpSession session = request.getSession(false);

        // Protect the welcome page
        if (session == null || session.getAttribute("username") == null) {
            response.sendRedirect("login/login.html");
            return;
        }

        String username = (String) session.getAttribute("username");

        response.setContentType("text/html;charset=UTF-8");

        PrintWriter out = response.getWriter();

        out.println("<html><body>");
        out.println("<h1>Welcome, " + username + "!</h1>");
        out.println("<p>You have successfully logged in.</p>");
        out.println("<a href='logout'>Logout</a>");
        out.println("</body></html>");
    }
}
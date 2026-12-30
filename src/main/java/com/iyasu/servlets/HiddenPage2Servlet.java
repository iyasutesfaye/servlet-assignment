package com.iyasu.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/hidden-page2")
public class HiddenPage2Servlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");

        if (username == null || username.trim().isEmpty()) {
            response.sendRedirect(request.getContextPath()
                    + "/hidden/page1.html");
            return;
        }

        response.setContentType("text/html;charset=UTF-8");

        String safeName = username.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");

        PrintWriter out = response.getWriter();

        out.println("<html><body>");
        out.println("<h1>Hidden Fields - Page 2</h1>");
        out.println("<h2>Welcome, " + safeName + "!</h2>");
        out.println("<p>Your name was received from Page 1.</p>");

        // Send the username to Page 3 using a hidden field
        out.println("<form action='" + request.getContextPath()
                + "/hidden-page3' method='post'>");

        out.println("<input type='hidden' name='username' value='"
                + safeName + "'>");

        out.println("<button type='submit'>Continue to Page 3</button>");
        out.println("</form>");

        out.println("</body></html>");
    }
}
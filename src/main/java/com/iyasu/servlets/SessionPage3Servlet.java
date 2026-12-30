
package com.iyasu.servlets;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/session-page3")
public class SessionPage3Servlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response) throws IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("username") == null) {
            response.sendRedirect(request.getContextPath()
                    + "/session/page1.html");
            return;
        }

        String username = (String) session.getAttribute("username");

        String safeName = username.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");

        response.setContentType("text/html;charset=UTF-8");

        response.getWriter().println("<!DOCTYPE html>");
        response.getWriter().println("<html><body>");
        response.getWriter().println("<h2>HttpSession - Page 3</h2>");
        response.getWriter().println("<h3>Hello again, " + safeName + "!</h3>");

        response.getWriter().println(
                "<p>Session ID: " + session.getId() + "</p>");

        response.getWriter().println(
                "<a href='" + request.getContextPath()
                + "/session/page1.html'>Start Again</a>");

        response.getWriter().println("</body></html>");
    }
}

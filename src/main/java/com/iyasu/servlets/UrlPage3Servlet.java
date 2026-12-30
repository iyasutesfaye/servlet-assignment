
package com.iyasu.servlets;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/url-page3")
public class UrlPage3Servlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response) throws IOException {

        String username = request.getParameter("username");

        if (username == null || username.trim().isEmpty()) {
            response.sendRedirect(request.getContextPath()
                    + "/urlrewriting/page1.html");
            return;
        }

        String safeName = username.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");

        response.setContentType("text/html;charset=UTF-8");

        response.getWriter().println("<!DOCTYPE html>");
        response.getWriter().println("<html><body>");
        response.getWriter().println("<h2>URL Rewriting - Page 3</h2>");
        response.getWriter().println("<h3>Hello again, " + safeName + "!</h3>");
        response.getWriter().println(
                "<a href='" + request.getContextPath()
                + "/urlrewriting/page1.html'>Start Again</a>");
        response.getWriter().println("</body></html>");
    }
}

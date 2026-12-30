
package com.iyasu.servlets;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@WebServlet("/url-page2")
public class UrlPage2Servlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response) throws IOException {

        String username = request.getParameter("username");

        if (username == null || username.trim().isEmpty()) {
            response.sendRedirect(request.getContextPath()
                    + "/urlrewriting/page1.html");
            return;
        }

        String encodedName = URLEncoder.encode(
                username, StandardCharsets.UTF_8);

        response.sendRedirect(request.getContextPath()
                + "/url-page2?username=" + encodedName);
    }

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
        response.getWriter().println("<h2>URL Rewriting - Page 2</h2>");
        response.getWriter().println("<h3>Hello, " + safeName + "!</h3>");

        response.getWriter().println(
            "<a href='" + request.getContextPath()
            + "/url-page3?username=" + URLEncoder.encode(
                username, StandardCharsets.UTF_8)
            + "'>Continue to Page 3</a>");

        response.getWriter().println("</body></html>");
    }
}

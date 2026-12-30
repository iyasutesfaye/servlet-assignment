package com.iyasu.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

@WebServlet("/cookie-page2")
public class CookiePage2Servlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        String username = getUsernameFromCookie(request);

        if (username == null) {
            response.sendRedirect(request.getContextPath()
                    + "/cookies/page1.html");
            return;
        }

        response.setContentType("text/html;charset=UTF-8");

        PrintWriter out = response.getWriter();

        out.println("<html><body>");
        out.println("<h1>Cookies - Page 2</h1>");
        out.println("<h2>Welcome, " + escapeHtml(username) + "!</h2>");
        out.println("<p>Your name was retrieved from a cookie.</p>");
        out.println("<a href='" + request.getContextPath()
        + "/cookie-page3'>Go to Page 3</a>");
        out.println("</body></html>");
    }

    private String getUsernameFromCookie(HttpServletRequest request) {

        Cookie[] cookies = request.getCookies();

        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if ("username".equals(cookie.getName())) {
                    return URLDecoder.decode(
                            cookie.getValue(), StandardCharsets.UTF_8);
                }
            }
        }

        return null;
    }

    private String escapeHtml(String value) {
        return value.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#39;");
    }
}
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

@WebServlet("/cookie-page3")
public class CookiePage3Servlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        String username = null;

        Cookie[] cookies = request.getCookies();

        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if ("username".equals(cookie.getName())) {
                    username = URLDecoder.decode(
                            cookie.getValue(), StandardCharsets.UTF_8);
                    break;
                }
            }
        }

        if (username == null) {
            response.sendRedirect(request.getContextPath()
                    + "/cookies/page1.html");
            return;
        }

        response.setContentType("text/html;charset=UTF-8");

        PrintWriter out = response.getWriter();

        String safeName = username.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");

        out.println("<html><body>");
        out.println("<h1>Cookies - Page 3</h1>");
        out.println("<h2>Welcome again, " + safeName + "!</h2>");
        out.println("<p>Your name was remembered using a cookie.</p>");
        out.println("<a href='" + request.getContextPath()
                + "/cookies/page1.html'>Start Again</a>");
        out.println("</body></html>");
    }
}
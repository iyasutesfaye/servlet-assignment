package com.iyasu.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@WebServlet("/cookie-save")
public class CookieSaveServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");

        if (username == null || username.trim().isEmpty()) {
            response.sendRedirect(request.getContextPath()
                    + "/cookies/page1.html");
            return;
        }

        // Create a cookie containing the username
        String encodedName = URLEncoder.encode(
                username.trim(), StandardCharsets.UTF_8);

        Cookie cookie = new Cookie("username", encodedName);

        // Keep the cookie for 10 minutes
        cookie.setMaxAge(10 * 60);

        // Make it available to the cookies pages
        cookie.setPath(request.getContextPath() + "/");

        // Send the cookie to the browser
        response.addCookie(cookie);

        // Open Page 2
        response.sendRedirect(request.getContextPath()
        + "/cookie-page2");
    }
}
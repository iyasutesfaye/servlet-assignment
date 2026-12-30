
package com.iyasu.servlets;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/session-start")
public class SessionStartServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response) throws IOException {

        String username = request.getParameter("username");

        if (username == null || username.trim().isEmpty()) {
            response.sendRedirect(request.getContextPath()
                    + "/session/page1.html");
            return;
        }

        HttpSession session = request.getSession();

        session.setAttribute("username", username);

        // Session expires after one minute of inactivity.
        session.setMaxInactiveInterval(60);

        response.sendRedirect(request.getContextPath()
                + "/session-page2");
    }
}

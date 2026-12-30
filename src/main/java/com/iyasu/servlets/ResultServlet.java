package com.iyasu.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/result")
public class ResultServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        // Include the common header
        request.getRequestDispatcher("/header").include(request, response);

        String username = (String) request.getAttribute("username");

        PrintWriter out = response.getWriter();

        out.println("<h2>Processing Result</h2>");
        out.println("<p>Hello, " + username + "!</p>");
        out.println("<p>Your request was forwarded successfully.</p>");

        out.println("<a href='redirect'>Go to another page</a>");
    }
}
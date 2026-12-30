package com.iyasu.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/process")
public class ProcessServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        // Get the username from the form
        String username = request.getParameter("username");

        // Store username in the request
        request.setAttribute("username", username);

        // Forward the same request to ResultServlet
        request.getRequestDispatcher("/result").forward(request, response);
    }
}
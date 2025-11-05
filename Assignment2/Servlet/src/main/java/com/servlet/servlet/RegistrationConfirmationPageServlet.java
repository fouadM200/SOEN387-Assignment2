package com.servlet.servlet2;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(name = "registrationConfirmationPageServlet", value = "/confirmation")
public class RegistrationConfirmationPageServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        HttpSession session = request.getSession();

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html lang='en'>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<title>Registration Confirmation Message</title>");
        out.println("<style>");
        out.println("body { padding:20px; display:flex; justify-content:center; height:100vh; margin:0; }");
        out.println("div { background-color:#e6e6e6; border:2px solid #000000; border-radius:5px; height:200px; padding:30px; text-align:center; box-shadow:0 4px 8px rgba(0,0,0,0.2); }");
        out.println("button { padding:8px 16px; background-color:#007BFF; border:none; color:white; border-radius:5px; cursor:pointer; }");
        out.println("button:hover { background-color:#0095ff; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<div>");
        out.println("<h1>Registration Confirmed!</h1>");
        out.println("<p>Thank you - your registrations have been recorded.</p>");
        out.println("<p>An email confirmation is <i>not</i> required for this assignment.</p>");
        out.println("<br>");
        out.println("<form action='events' method='GET'><button type='submit'>Back to Events</button></form>");
        out.println("</div>");
        out.println("</body>");
        out.println("</html>");
        out.close();
        session.removeAttribute("registrations");
        session.setAttribute("registrationCount", 0);
    }
}
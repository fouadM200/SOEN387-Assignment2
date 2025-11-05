package com.servlet.servlet2;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@WebServlet(name = "registerServlet", value = "/register")
public class RegisterServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        HttpSession session = request.getSession();

        // Retrieve submitted values
        String eventName = request.getParameter("eventName");
        String participants = request.getParameter("participants");
        String date = "";
        String price = "";

        // Hardcode event date
        switch (eventName) {
            case "Tech Talk: Modern Web Patterns":
                date = "Oct 8, 2025 - 18:00";
                break;
            case "Hands-on Workshop: REST APIs":
                date = "Oct 15, 2025 - 14:00";
                break;
            case "24-Hour Hackathon":
                date = "Nov 2, 2025 - 09:00";
                break;
            default:
                date = "TBA";
        };

        // Hardcode event price per person
        switch (eventName) {
            case "Tech Talk: Modern Web Patterns":
                price = "15";
                break;
            case "Hands-on Workshop: REST APIs":
                price = "25";
                break;
            case "24-Hour Hackathon":
                price = "10";
                break;
            default:
                price = "0";
        };

        // Create registration entry
        Map<String, String> registration = new HashMap<>();
        registration.put("eventName", eventName);
        registration.put("date", date);
        registration.put("participants", participants);
        registration.put("price", price);

        // Save to session
        List<Map<String, String>> registrations = (List<Map<String, String>>) session.getAttribute("registrations");
        if (registrations == null) {
            registrations = new ArrayList<>();
        }
        registrations.add(registration);
        session.setAttribute("registrations", registrations);

        // Redirect back to event listing
        response.sendRedirect("events");
    }
}
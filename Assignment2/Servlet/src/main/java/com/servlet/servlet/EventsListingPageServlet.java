package com.servlet.servlet2;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet(name = "eventsListingServlet", value = "/events")
public class EventsListingPageServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        HttpSession session = request.getSession();
        List<String> registrations = (List<String>) session.getAttribute("registrations");

        int count = (registrations == null) ? 0 : registrations.size();

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // Start HTML
        out.println("<!DOCTYPE html>");
        out.println("<html lang='en'>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<title>Event Listing</title>");
        out.println("<style>");
        out.println("header { display:flex; justify-content:space-between; align-items:center; padding:10px 20px; background-color:#dad9d9; border-radius:5px; }");
        out.println("#events-container { display:grid; grid-template-columns:repeat(3, 1fr); gap:20px; margin-top:20px; }");
        out.println(".events { background-color:#f3f3f3; border:1px solid #ccc; border-radius:5px; padding:15px; }");
        out.println(".price, .details { color:gray; }");
        out.println("button { padding:8px 16px; background-color:#007BFF; border:none; color:white; border-radius:5px; cursor:pointer; }");
        out.println("button:hover { background-color:#0095ff; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");

        // Header with dynamic count
        out.println("<header>");
        out.println("<h1>Upcoming Events</h1>");
        out.println("<form action='summary' method='GET'><button type='submit'>My Registrations (" + count + ")</button></form>");
        out.println("</header>");

        // Main content
        out.println("<main>");
        out.println("<p>Choose number of participants then click <b>Register</b>.</p>");
        out.println("<div id='events-container'>");

        // Event 1
        out.println("<div class='events'>");
        out.println("<h3>Tech Talk: Modern Web Patterns</h3>");
        out.println("<p class='details'>Date: Oct 8, 2025 - 18:00 | Location: Room H 110 SGW</p>");
        out.println("<p>Short talk about modern web architecture patterns and best practices for team projects</p>");
        out.println("<form action='register' method='POST'>");
        out.println("<input type='hidden' name='eventName' value='Tech Talk: Modern Web Patterns'>");
        out.println("<label>Participants:</label>");
        out.println("<select name='participants'><option value='1'>1</option><option value='2'>2</option><option value='3'>3</option><option value='4'>4</option><option value='5'>5</option></select>");
        out.println("<br><br><button type='submit'>Register</button>");
        out.println("<span class='price'>Price: $15 / participant</span>");
        out.println("</form>");
        out.println("</div>");

        // Event 2
        out.println("<div class='events'>");
        out.println("<h3>Hands-on Workshop: REST APIs</h3>");
        out.println("<p class='details'>Date: Oct 15, 2025 - 14:00 | Location: Room H 962 SGW</p>");
        out.println("<p>Practical workshop where attendees build and consume REST APIs using Express and Java Servlets.</p>");
        out.println("<form action='register' method='POST'>");
        out.println("<input type='hidden' name='eventName' value='Hands-on Workshop: REST APIs'>");
        out.println("<label>Participants:</label>");
        out.println("<select name='participants'><option value='1'>1</option><option value='2'>2</option><option value='3'>3</option><option value='4'>4</option><option value='5'>5</option></select>");
        out.println("<br><br><button type='submit'>Register</button>");
        out.println("<span class='price'>Price: $25 / participant</span>");
        out.println("</form>");
        out.println("</div>");

        // Event 3
        out.println("<div class='events'>");
        out.println("<h3>24-Hour Hackathon</h3>");
        out.println("<p class='details'>Date: Nov 2, 2025 - 09:00 | Location: Mezzanine Hall SGW</p>");
        out.println("<p>Team-based hackathon. Bring your laptop and ideas. Limited spots available.</p>");
        out.println("<form action='register' method='POST'>");
        out.println("<input type='hidden' name='eventName' value='24-Hour Hackathon'>");
        out.println("<label>Participants:</label>");
        out.println("<select name='participants'><option value='1'>1</option><option value='2'>2</option><option value='3'>3</option><option value='4'>4</option><option value='5'>5</option></select>");
        out.println("<br><br><button type='submit'>Register</button>");
        out.println("<span class='price'>Price: $10 / participant</span>");
        out.println("</form>");
        out.println("</div>");

        out.println("</div>");
        out.println("</main>");
        out.println("</body></html>");
        out.close();
    }
}
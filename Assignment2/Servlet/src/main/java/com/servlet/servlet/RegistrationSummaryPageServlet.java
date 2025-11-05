package com.servlet.servlet2;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import java.util.Map;

@WebServlet(name = "registrationSummaryServlet", value = "/summary")
public class RegistrationSummaryPageServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        HttpSession session = request.getSession();
        List<Map<String, String>> registrations = (List<Map<String, String>>) session.getAttribute("registrations");

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html lang='en'>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<title>Registration Summary</title>");
        out.println("<style>");
        out.println("header { display:flex; justify-content:space-between; align-items:center; padding:10px 20px; background-color:#dad9d9; }");
        out.println("table { width:100%; border-collapse:collapse; border:1px solid darkgrey; margin-top:20px; }");
        out.println("th, td { border:1px solid darkgrey; padding:8px; text-align:left; }");
        out.println("th { background-color:lightgray; }");
        out.println("button { padding:8px 16px; background-color:#007BFF; border:none; color:white; border-radius:5px; cursor:pointer; }");
        out.println("button:hover { background-color:#0095ff; }");
        out.println(".button-container { display: flex; gap: 10px; margin-top: 20px; }");
        out.println("#NoRegistrationsYet { text-align: center; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");

        // Header
        out.println("<header>");
        out.println("<h1>My Registrations</h1>");
        out.println("<form action='events' method='GET'><button type='submit'>Continue Browsing</button></form>");
        out.println("</header>");

        // Table
        out.println("<main>");
        out.println("<table>");
        out.println("<tr><th>Event</th>");
        out.println("<th>Date / Time</th>");
        out.println("<th>Participants</th>");
        out.println("<th>Price / Participant</th>");
        out.println("<th>Total</th>");
        out.println("<th>Actions</th></tr>");


        if (registrations != null && !registrations.isEmpty()) {
            for (int i=0; i<registrations.size(); i++) {
                Map<String, String> reg = registrations.get(i);
                String eventName = reg.get("eventName");
                String date = reg.get("date");
                String participants = reg.get("participants");
                String price = reg.get("price");

                int total = Integer.parseInt(participants) * Integer.parseInt(price);

                out.println("<tr>");
                out.println("<td>" + eventName + "</td>");
                out.println("<td>" + date + "</td>");
                out.println("<td>");
                out.println("<form action='eventActions' method='POST'>");
                out.println("<input type='hidden' name='index' value='" + i + "'>");
                out.println("<input type='hidden' name='eventName' value='" + eventName + "'>");
                out.println("<input type='hidden' name='price' value='" + price + "'>");
                out.println("<input type='text' name='participants' value='" + participants + "'>");
                out.println("<button type='submit' name='action' value='update' id='update'>Update</button>");
                out.println("</td>");
                out.println("<td>$" + price + "</td>");
                out.println("<td>$" + total + "</td>");
                out.println("<td><button type='submit' name='action' value='cancel'>Cancel</button></form></td>");
                out.println("</tr>");
            }
        } else {
            out.println("<tr><td colspan='6' id='NoRegistrationsYet'>No registrations yet.</td></tr>");
        }

        out.println("</table><br>");
        out.println("<div class='button-container'>");
        out.println("<form action='events' method='GET'><button type='submit'>Continue Browsing</button></form>");
        out.println("<form action='confirmation' method='POST'><button type='submit'>Confirm Registration</button></form>");
        out.println("</div>");
        out.println("</main>");
        out.println("</body></html>");
    }
}
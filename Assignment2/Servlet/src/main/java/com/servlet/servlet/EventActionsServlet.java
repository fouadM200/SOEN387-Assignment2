package com.servlet.servlet2;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import java.util.Map;

@WebServlet(name = "eventActions", value = "/eventActions")
public class EventActionsServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        String action = request.getParameter("action");

        // If the "Update" button was triggered
        if (action.equals("update")) {
            // Read submitted fields
            String eventName = request.getParameter("eventName");
            int participants = Integer.parseInt(request.getParameter("participants"));

            if (participants == 0) {
                response.setContentType("text/html");
                PrintWriter out = response.getWriter();
                out.println("<script type='text/javascript'>");
                out.println("alert('Number of participants must be greater than 0. Please try again.');");
                out.println("window.location.href = 'summary';");
                out.println("</script>");
                return;
            }

            // Get the registrations list from the session
            List<Map<String, String>> registrations =
                    (List<Map<String, String>>) session.getAttribute("registrations");

            if (registrations != null) {
                // Find the matching registration and update the new participants value number
                for (Map<String, String> reg : registrations) {
                    if (eventName.equals(reg.get("eventName"))) {
                        reg.put("participants", String.valueOf(participants));
                        break;
                    }
                }
            }

            // Go back to the summary page
            response.sendRedirect("summary");
        }
        // If the "Cancel" button was triggered
        else if (action.equals("cancel")) {
            int index = Integer.parseInt(request.getParameter("index"));
            List<Map<String, String>> registration =
                    (List<Map<String, String>>) session.getAttribute("registrations");
            if (registration == null) {
                response.sendRedirect("summary");
                return;
            }
            registration.remove(index);
            session.setAttribute("registrations", registration);

            // Go back to the summary page
            response.sendRedirect("summary");
        }
    }
}
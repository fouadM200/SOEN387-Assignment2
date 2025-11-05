<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<%@ page import="java.util.*" %>

<%
    List<Map<String, String>> registrations = (List<Map<String, String>>) session.getAttribute("registrations");
    if (registrations == null) {
        registrations = new ArrayList<>();
        session.setAttribute("registrations", registrations);
    }

    // Handle POST actions (Update or Cancel)
    if ("POST".equalsIgnoreCase(request.getMethod())) {
        String action = request.getParameter("action");
        String indexParam = request.getParameter("index");
        if (indexParam != null && !indexParam.isEmpty()) {
            int index = Integer.parseInt(indexParam);

            if (index >= 0 && index < registrations.size()) {
                Map<String, String> reg = registrations.get(index);

                if ("update".equals(action)) {
                    String newParticipants = request.getParameter("participants");

                    try {
                        int newCount = Integer.parseInt(newParticipants);

                        if (newCount <= 0) {
                            out.println("<script>alert('Number of participants must be greater than 0. Please try again.');</script>");
                        } else {
                            reg.put("participants", String.valueOf(newCount));
                        }

                    } catch (NumberFormatException e) {
                        out.println("<script>alert('Invalid input: please enter a valid number.');</script>");
                    }

                } else if ("cancel".equals(action)) {
                    registrations.remove(index);
                }
            }
        }
    }
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Registration Summary</title>
    <style>
        header {
            display: flex;
            justify-content: space-between;
            align-items: center;
            padding: 10px 20px;
            background-color: #dad9d9;
        }
        table {
            width: 100%;
            border-collapse: collapse;
            border: 1px solid darkgrey;
            margin-top: 20px;
        }
        th, td {
            border: 1px solid darkgrey;
            padding: 8px;
            text-align: left;
        }
        th {
            background-color: lightgray;
        }
        button {
            padding: 8px 16px;
            background-color: #007BFF;
            border: none;
            color: white;
            border-radius: 5px;
            cursor: pointer;
        }
        button:hover {
            background-color: #0095ff;
        }
        .button-container {
            display: flex;
            gap: 10px;
            margin-top: 20px;
        }
        #NoRegistrationsYet {
            text-align: center;
        }
    </style>
</head>
<body>

<header>
    <h1>My Registrations</h1>
    <form action="events.jsp" method="GET">
        <button type="submit">Continue Browsing</button>
    </form>
</header>

<main>
    <table>
        <tr>
            <th>Event</th>
            <th>Date / Time</th>
            <th>Participants</th>
            <th>Price / Participant</th>
            <th>Total</th>
            <th>Actions</th>
        </tr>

        <%
            if (registrations != null && !registrations.isEmpty()) {
                for (int i = 0; i < registrations.size(); i++) {
                    Map<String, String> reg = registrations.get(i);
                    String eventName = reg.get("eventName");
                    String date = reg.get("date");
                    String participants = reg.get("participants");
                    String price = reg.get("price");
                    int total = Integer.parseInt(participants) * Integer.parseInt(price);
        %>
        <tr>
            <td><%= eventName %></td>
            <td><%= date %></td>
            <td>
                <form method="POST">
                    <input type="hidden" name="index" value="<%= i %>">
                    <input type="hidden" name="eventName" value="<%= eventName %>">
                    <input type="hidden" name="price" value="<%= price %>">
                    <input type="text" name="participants" value="<%= participants %>">
                    <button type="submit" name="action" value="update" id="update">Update</button>
            </td>
            <td>$<%= price %></td>
            <td>$<%= total %></td>
            <td>
                <button type="submit" name="action" value="cancel">Cancel</button>
                </form>
            </td>
        </tr>
        <%
            }
        } else {
        %>
        <tr>
            <td colspan="6" id="NoRegistrationsYet">No registrations yet.</td>
        </tr>
        <%
            }
        %>
    </table>

    <br>
    <div class="button-container">
        <form action="events.jsp" method="GET">
            <button type="submit">Continue Browsing</button>
        </form>
        <form action="confirmation.jsp" method="POST">
            <button type="submit">Confirm Registration</button>
        </form>
    </div>
</main>

</body>
</html>
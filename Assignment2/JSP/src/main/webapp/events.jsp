<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<%@ page import="java.util.*" %>
<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<%@ page import="java.util.*" %>
<%
    List<Map<String, String>> registrations = (List<Map<String, String>>) session.getAttribute("registrations");
    if (registrations == null) {
        registrations = new ArrayList<>();
        session.setAttribute("registrations", registrations);
    }

    if ("POST".equalsIgnoreCase(request.getMethod())) {
        String eventName = request.getParameter("eventName");
        String participants = request.getParameter("participants");

        if (eventName != null && participants != null) {
            String price = switch (eventName) {
                case "Tech Talk: Modern Web Patterns" -> "15";
                case "Hands-on Workshop: REST APIs" -> "25";
                case "24-Hour Hackathon" -> "10";
                default -> "0";
            };

            String date = switch (eventName) {
                case "Tech Talk: Modern Web Patterns" -> "Oct 8, 2025 - 18:00";
                case "Hands-on Workshop: REST APIs" -> "Oct 15, 2025 - 14:00";
                case "24-Hour Hackathon" -> "Nov 2, 2025 - 09:00";
                default -> "TBD";
            };

            Map<String, String> reg = new HashMap<>();
            reg.put("eventName", eventName);
            reg.put("participants", participants);
            reg.put("price", price);
            reg.put("date", date);
            registrations.add(reg);
        }
    }

    int count = registrations.size();
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Event Listing</title>
    <style>
        header {
            display: flex;
            justify-content: space-between;
            align-items: center;
            padding: 10px 20px;
            background-color: #dad9d9;
            border-radius: 5px;
        }
        #events-container {
            display: grid;
            grid-template-columns: repeat(3, 1fr);
            gap: 20px;
            margin-top: 20px;
        }
        .events {
            background-color: #f3f3f3;
            border: 1px solid #ccc;
            border-radius: 5px;
            padding: 15px;
        }
        .price, .details {
            color: gray;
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
    </style>
</head>
<body>

<!-- Header with dynamic count -->
<header>
    <h1>Upcoming Events</h1>
    <form action="summary.jsp" method="GET">
        <button type="submit">My Registrations (<%= count %>)</button>
    </form>
</header>

<main>
    <p>Choose number of participants then click <b>Register</b>.</p>

    <div id="events-container">

        <!-- Event 1 -->
        <div class="events">
            <h3>Tech Talk: Modern Web Patterns</h3>
            <p class="details">Date: Oct 8, 2025 - 18:00 | Location: Room H 110 SGW</p>
            <p>Short talk about modern web architecture patterns and best practices for team projects</p>
            <form method="POST">
                <input type="hidden" name="eventName" value="Tech Talk: Modern Web Patterns">
                <label>Participants:</label>
                <select name="participants">
                    <option value="1">1</option>
                    <option value="2">2</option>
                    <option value="3">3</option>
                    <option value="4">4</option>
                    <option value="5">5</option>
                </select>
                <br><br>
                <button type="submit">Register</button>
                <span class="price">Price: $15 / participant</span>
            </form>
        </div>

        <!-- Event 2 -->
        <div class="events">
            <h3>Hands-on Workshop: REST APIs</h3>
            <p class="details">Date: Oct 15, 2025 - 14:00 | Location: Room H 962 SGW</p>
            <p>Practical workshop where attendees build and consume REST APIs using Express and Java Servlets.</p>
            <form method="POST">
                <input type="hidden" name="eventName" value="Hands-on Workshop: REST APIs">
                <label>Participants:</label>
                <select name="participants">
                    <option value="1">1</option>
                    <option value="2">2</option>
                    <option value="3">3</option>
                    <option value="4">4</option>
                    <option value="5">5</option>
                </select>
                <br><br>
                <button type="submit">Register</button>
                <span class="price">Price: $25 / participant</span>
            </form>
        </div>

        <!-- Event 3 -->
        <div class="events">
            <h3>24-Hour Hackathon</h3>
            <p class="details">Date: Nov 2, 2025 - 09:00 | Location: Mezzanine Hall SGW</p>
            <p>Team-based hackathon. Bring your laptop and ideas. Limited spots available.</p>
            <form method="POST">
                <input type="hidden" name="eventName" value="24-Hour Hackathon">
                <label>Participants:</label>
                <select name="participants">
                    <option value="1">1</option>
                    <option value="2">2</option>
                    <option value="3">3</option>
                    <option value="4">4</option>
                    <option value="5">5</option>
                </select>
                <br><br>
                <button type="submit">Register</button>
                <span class="price">Price: $10 / participant</span>
            </form>
        </div>

    </div>
</main>

</body>
</html>

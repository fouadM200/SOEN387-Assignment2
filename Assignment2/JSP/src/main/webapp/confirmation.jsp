<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<%
    session.removeAttribute("registrations");
    session.setAttribute("registrationCount", 0);
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Registration Confirmation Message</title>
    <style>
        body {
            padding: 20px;
            display: flex;
            justify-content: center;
            height: 100vh;
            margin: 0;
        }
        div {
            background-color: #e6e6e6;
            border: 2px solid #000000;
            border-radius: 5px;
            height: 200px;
            padding: 30px;
            text-align: center;
            box-shadow: 0 4px 8px rgba(0, 0, 0, 0.2);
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
<div>
    <h1>Registration Confirmed!</h1>
    <p>Thank you - your registrations have been recorded.</p>
    <p>An email confirmation is <i>not</i> required for this assignment.</p>
    <br>
    <form action="events.jsp" method="GET">
        <button type="submit">Back to Events</button>
    </form>
</div>
</body>
</html>

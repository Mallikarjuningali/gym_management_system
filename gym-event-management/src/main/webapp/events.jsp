<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>All Gym Events</title>
    <link rel="stylesheet" href="css/style.css">
    <script src="js/script.js" defer></script>
</head>
<body>
    <div class="container">
        <h1>All Gym Events</h1>
        <nav>
            <a href="index.jsp" class="button button-secondary">Home</a>
            <a href="addEvent" class="button button-secondary">Add New Event</a>
        </nav>

        <%-- Display success/error messages --%>
        <c:if test="${param.status eq 'success'}">
            <div class="message success">Event added successfully!</div>
        </c:if>
        <c:if test="${param.status eq 'deleted'}">
            <div class="message success">Event deleted successfully!</div>
        </c:if>
        <c:if test="${param.status eq 'error'}">
            <div class="message error">Error: ${param.message}</div>
        </c:if>
        <c:if test="${requestScope.errorMessage != null}">
            <div class="message error">${requestScope.errorMessage}</div>
        </c:if>

        <c:choose>
            <c:when test="${empty events}">
                <p class="no-events">No events found. Why not <a href="addEvent">add one</a>?</p>
            </c:when>
            <c:otherwise>
                <div class="event-grid">
                    <c:forEach var="event" items="${events}">
                        <div class="event-card">
                            <h2>${event.name}</h2>
                            <p><strong>Date:</strong> ${event.date}</p>
                            <p><strong>Time:</strong> ${event.time}</p>
                            <p><strong>Trainer:</strong> ${event.trainer}</p>
                            <p><strong>Capacity:</strong> ${event.capacity}</p>
                            <p class="description">${event.description}</p>
                            <div class="event-actions">
                                <%-- Delete button with JavaScript confirmation --%>
                                <a href="deleteEvent?id=${event.id}" class="button button-danger" onclick="return confirmDelete();">Delete</a>
                                <%-- Add an "Edit" link if you implement update functionality later --%>
                                <%-- <a href="editEvent?id=${event.id}" class="button button-edit">Edit</a> --%>
                            </div>
                        </div>
                    </c:forEach>
                </div>
            </c:otherwise>
        </c:choose>
    </div>
</body>
</html>

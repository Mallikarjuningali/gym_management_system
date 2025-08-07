package com.gymevents.servlet;

import com.gymevents.dao.EventDAO;
import com.gymevents.model.Event;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

// Servlet to handle listing all gym events
@WebServlet("/listEvents") // Maps this servlet to the /listEvents URL
public class ListEventsServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private EventDAO eventDAO;

    // Initialize the servlet and EventDAO
    public void init() {
        eventDAO = new EventDAO();
    }

    // Handles GET requests (e.g., displaying the list of events)
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            // Retrieve all events from the database
            List<Event> events = eventDAO.getAllEvents();
            // Set the list of events as a request attribute
            request.setAttribute("events", events);

            // Forward to the events.jsp page to display the events
            request.getRequestDispatcher("/events.jsp").forward(request, response);
        } catch (Exception e) {
            // Log the exception and display an error message
            e.printStackTrace();
            request.setAttribute("errorMessage", "Failed to retrieve events: " + e.getMessage());
            request.getRequestDispatcher("/error.jsp").forward(request, response); // You might want an error.jsp
        }
    }
}

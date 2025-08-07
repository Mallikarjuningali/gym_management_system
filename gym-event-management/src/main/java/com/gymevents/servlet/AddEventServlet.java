package com.gymevents.servlet;

import com.gymevents.dao.EventDAO;
import com.gymevents.model.Event;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Date;
import java.sql.Time;

// Servlet to handle adding new gym events
@WebServlet("/addEvent") // Maps this servlet to the /addEvent URL
public class AddEventServlet extends HttpServlet {
    private static final long serialVersionUID = 1L; // For serialization
    private EventDAO eventDAO; // Instance of EventDAO for database operations

    // Initialize the servlet and EventDAO
    public void init() {
        eventDAO = new EventDAO();
    }

    // Handles GET requests (e.g., displaying the add event form)
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Forward to the addEvent.jsp page to display the form
        request.getRequestDispatcher("/addEvent.jsp").forward(request, response);
    }

    // Handles POST requests (e.g., submitting the add event form)
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Retrieve form parameters
        String name = request.getParameter("name");
        String description = request.getParameter("description");
        String dateStr = request.getParameter("date");
        String timeStr = request.getParameter("time");
        String capacityStr = request.getParameter("capacity");
        String trainer = request.getParameter("trainer");

        // Basic input validation
        if (name == null || name.trim().isEmpty() ||
            dateStr == null || dateStr.trim().isEmpty() ||
            timeStr == null || timeStr.trim().isEmpty() ||
            capacityStr == null || capacityStr.trim().isEmpty()) {
            request.setAttribute("errorMessage", "Please fill in all required fields (Name, Date, Time, Capacity).");
            request.getRequestDispatcher("/addEvent.jsp").forward(request, response);
            return;
        }

        try {
            // Convert string parameters to appropriate types
            Date date = Date.valueOf(dateStr);
            Time time = Time.valueOf(timeStr + ":00"); // Append seconds for Time.valueOf
            int capacity = Integer.parseInt(capacityStr);

            // Create a new Event object
            Event newEvent = new Event(name, description, date, time, capacity, trainer);

            // Add the event to the database
            boolean success = eventDAO.addEvent(newEvent);

            if (success) {
                // Redirect to the events list page on success
                response.sendRedirect("listEvents?status=success");
            } else {
                // Set error message and forward back to the form
                request.setAttribute("errorMessage", "Failed to add event. Please try again.");
                request.getRequestDispatcher("/addEvent.jsp").forward(request, response);
            }
        } catch (IllegalArgumentException e) {
            // Handle invalid date/time/capacity format
            request.setAttribute("errorMessage", "Invalid date, time, or capacity format. Please use YYYY-MM-DD for date and HH:MM for time.");
            request.getRequestDispatcher("/addEvent.jsp").forward(request, response);
        } catch (Exception e) {
            // Catch any other unexpected errors
            e.printStackTrace();
            request.setAttribute("errorMessage", "An unexpected error occurred: " + e.getMessage());
            request.getRequestDispatcher("/addEvent.jsp").forward(request, response);
        }
    }
}

package com.gymevents.servlet;

import com.gymevents.dao.EventDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

// Servlet to handle deleting a gym event
@WebServlet("/deleteEvent") // Maps this servlet to the /deleteEvent URL
public class DeleteEventServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private EventDAO eventDAO;

    // Initialize the servlet and EventDAO
    public void init() {
        eventDAO = new EventDAO();
    }

    // Handles GET requests (deletion is typically done via POST for security,
    // but for simplicity in this example, we'll allow GET with confirmation)
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Get the event ID from the request parameter
        String eventIdStr = request.getParameter("id");

        if (eventIdStr == null || eventIdStr.trim().isEmpty()) {
            response.sendRedirect("listEvents?status=error&message=Invalid event ID.");
            return;
        }

        try {
            int eventId = Integer.parseInt(eventIdStr);
            // Delete the event from the database
            boolean success = eventDAO.deleteEvent(eventId);

            if (success) {
                // Redirect back to the events list with a success message
                response.sendRedirect("listEvents?status=deleted");
            } else {
                // Redirect with an error message if deletion failed
                response.sendRedirect("listEvents?status=error&message=Failed to delete event.");
            }
        } catch (NumberFormatException e) {
            // Handle invalid ID format
            response.sendRedirect("listEvents?status=error&message=Invalid event ID format.");
        } catch (Exception e) {
            // Catch any other unexpected errors
            e.printStackTrace();
            response.sendRedirect("listEvents?status=error&message=An unexpected error occurred during deletion.");
        }
    }
}

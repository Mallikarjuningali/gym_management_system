package com.gymevents.dao;

import com.gymevents.model.Event;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

// EventDAO handles all database operations related to Event objects
public class EventDAO {
    // Database connection details - IMPORTANT: Replace with your actual credentials
    private static final String JDBC_URL = "jdbc:mysql://localhost:3306/gym_events?useSSL=false&serverTimezone=UTC";
    private static final String JDBC_USERNAME = "root"; // Your MySQL username
    private static final String JDBC_PASSWORD = "password"; // Your MySQL password

    // SQL queries
    private static final String INSERT_EVENT_SQL = "INSERT INTO events (name, description, date, time, capacity, trainer) VALUES (?, ?, ?, ?, ?, ?)";
    private static final String SELECT_EVENT_BY_ID = "SELECT id, name, description, date, time, capacity, trainer FROM events WHERE id = ?";
    private static final String SELECT_ALL_EVENTS = "SELECT id, name, description, date, time, capacity, trainer FROM events ORDER BY date ASC, time ASC";
    private static final String DELETE_EVENT_SQL = "DELETE FROM events WHERE id = ?";
    private static final String UPDATE_EVENT_SQL = "UPDATE events SET name = ?, description = ?, date = ?, time = ?, capacity = ?, trainer = ? WHERE id = ?";

    // Constructor to load JDBC driver
    public EventDAO() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.err.println("MySQL JDBC Driver not found!");
            e.printStackTrace();
        }
    }

    // Method to establish a database connection
    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(JDBC_URL, JDBC_USERNAME, JDBC_PASSWORD);
    }

    /**
     * Inserts a new event into the database.
     * @param event The Event object to insert.
     * @return true if the event was added successfully, false otherwise.
     */
    public boolean addEvent(Event event) {
        boolean rowAffected = false;
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(INSERT_EVENT_SQL)) {

            preparedStatement.setString(1, event.getName());
            preparedStatement.setString(2, event.getDescription());
            preparedStatement.setDate(3, event.getDate());
            preparedStatement.setTime(4, event.getTime());
            preparedStatement.setInt(5, event.getCapacity());
            preparedStatement.setString(6, event.getTrainer());

            rowAffected = preparedStatement.executeUpdate() > 0;

        } catch (SQLException e) {
            printSQLException(e);
        }
        return rowAffected;
    }

    /**
     * Retrieves an event by its ID from the database.
     * @param eventId The ID of the event to retrieve.
     * @return The Event object if found, null otherwise.
     */
    public Event getEventById(int eventId) {
        Event event = null;
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_EVENT_BY_ID)) {

            preparedStatement.setInt(1, eventId);
            ResultSet rs = preparedStatement.executeQuery();

            if (rs.next()) {
                String name = rs.getString("name");
                String description = rs.getString("description");
                Date date = rs.getDate("date");
                Time time = rs.getTime("time");
                int capacity = rs.getInt("capacity");
                String trainer = rs.getString("trainer");
                event = new Event(eventId, name, description, date, time, capacity, trainer);
            }
        } catch (SQLException e) {
            printSQLException(e);
        }
        return event;
    }

    /**
     * Retrieves all events from the database.
     * @return A list of all Event objects.
     */
    public List<Event> getAllEvents() {
        List<Event> events = new ArrayList<>();
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_ALL_EVENTS)) {

            ResultSet rs = preparedStatement.executeQuery();

            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String description = rs.getString("description");
                Date date = rs.getDate("date");
                Time time = rs.getTime("time");
                int capacity = rs.getInt("capacity");
                String trainer = rs.getString("trainer");
                events.add(new Event(id, name, description, date, time, capacity, trainer));
            }
        } catch (SQLException e) {
            printSQLException(e);
        }
        return events;
    }

    /**
     * Deletes an event from the database by its ID.
     * @param eventId The ID of the event to delete.
     * @return true if the event was deleted successfully, false otherwise.
     */
    public boolean deleteEvent(int eventId) {
        boolean rowAffected = false;
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(DELETE_EVENT_SQL)) {

            preparedStatement.setInt(1, eventId);
            rowAffected = preparedStatement.executeUpdate() > 0;

        } catch (SQLException e) {
            printSQLException(e);
        }
        return rowAffected;
    }

    /**
     * Updates an existing event in the database.
     * @param event The Event object with updated details.
     * @return true if the event was updated successfully, false otherwise.
     */
    public boolean updateEvent(Event event) {
        boolean rowAffected = false;
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(UPDATE_EVENT_SQL)) {

            preparedStatement.setString(1, event.getName());
            preparedStatement.setString(2, event.getDescription());
            preparedStatement.setDate(3, event.getDate());
            preparedStatement.setTime(4, event.getTime());
            preparedStatement.setInt(5, event.getCapacity());
            preparedStatement.setString(6, event.getTrainer());
            preparedStatement.setInt(7, event.getId());

            rowAffected = preparedStatement.executeUpdate() > 0;

        } catch (SQLException e) {
            printSQLException(e);
        }
        return rowAffected;
    }

    // Helper method to print SQL exceptions
    private void printSQLException(SQLException ex) {
        for (Throwable e : ex) {
            if (e instanceof SQLException) {
                if (ignoreSQLException(((SQLException) e).getSQLState()) == false) {
                    e.printStackTrace(System.err);
                    System.err.println("SQLState: " + ((SQLException) e).getSQLState());
                    System.err.println("Error Code: " + ((SQLException) e).getErrorCode());
                    System.err.println("Message: " + e.getMessage());
                    Throwable t = ex.getCause();
                    while (t != null) {
                        System.out.println("Cause: " + t);
                        t = t.getCause();
                    }
                }
            }
        }
    }

    // Helper method to ignore common SQL states that are not critical errors
    private boolean ignoreSQLException(String sqlState) {
        // SQLState for "no data" (e.g., when deleting non-existent row)
        if (sqlState == null) {
            return false;
        }
        return sqlState.equalsIgnoreCase("02000");
    }
}

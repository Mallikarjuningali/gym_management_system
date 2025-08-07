package com.gymevents.model;

import java.sql.Date;
import java.sql.Time;

// Event Model class representing a gym event
public class Event {
    private int id;
    private String name;
    private String description;
    private Date date;
    private Time time;
    private int capacity;
    private String trainer;

    // Default constructor
    public Event() {
    }

    // Constructor for creating new events (without ID)
    public Event(String name, String description, Date date, Time time, int capacity, String trainer) {
        this.name = name;
        this.description = description;
        this.date = date;
        this.time = time;
        this.capacity = capacity;
        this.trainer = trainer;
    }

    // Constructor for retrieving events from DB (with ID)
    public Event(int id, String name, String description, Date date, Time time, int capacity, String trainer) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.date = date;
        this.time = time;
        this.capacity = capacity;
        this.trainer = trainer;
    }

    // Getter and Setter methods for all properties

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public Time getTime() {
        return time;
    }

    public void setTime(Time time) {
        this.time = time;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public String getTrainer() {
        return trainer;
    }

    public void setTrainer(String trainer) {
        this.trainer = trainer;
    }

    @Override
    public String toString() {
        return "Event{" +
               "id=" + id +
               ", name='" + name + '\'' +
               ", description='" + description + '\'' +
               ", date=" + date +
               ", time=" + time +
               ", capacity=" + capacity +
               ", trainer='" + trainer + '\'' +
               '}';
    }
}

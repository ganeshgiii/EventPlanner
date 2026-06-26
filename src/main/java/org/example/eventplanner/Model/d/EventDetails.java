package org.example.eventplanner.Model.d;

import java.time.LocalDate;

public class EventDetails {
    private String eventName;
    private LocalDate eventDate;
   public EventDetails(String eventName,LocalDate eventDate){
        this.eventName=eventName;
        this.eventDate=eventDate;
    }
    public String getEventName(){
        return eventName;
    }
    public LocalDate getEventDate(){
        return eventDate;
    }
}

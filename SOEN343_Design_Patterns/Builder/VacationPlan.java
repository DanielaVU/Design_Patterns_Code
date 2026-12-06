package builder;

import java.util.ArrayList;
import java.util.List;

public class VacationPlan {
    private final String hotel;
    private final List<String> events;
    private final List<String> restaurants;
    private final int admissionTickets;
    private VacationPlan(Builder builder) {
        hotel = builder.hotel; events = List.copyOf(builder.events);
        restaurants = List.copyOf(builder.restaurants); admissionTickets = builder.admissionTickets;
    }
    public String toString() {
        return "Hotel: " + hotel + "; events: " + events + "; restaurants: " + restaurants + "; tickets: " + admissionTickets;
    }
    public static class Builder {
        private String hotel = "None";
        private final List<String> events = new ArrayList<>();
        private final List<String> restaurants = new ArrayList<>();
        private int admissionTickets;
        public Builder hotel(String hotel) { this.hotel = hotel; return this; }
        public Builder addEvent(String event) { events.add(event); return this; }
        public Builder reserveRestaurant(String restaurant) { restaurants.add(restaurant); return this; }
        public Builder admissionTickets(int tickets) {
            if (tickets < 0) { throw new IllegalArgumentException("Negative tickets"); }
            admissionTickets = tickets; return this;
        }
        public VacationPlan build() { return new VacationPlan(this); }
    }
}

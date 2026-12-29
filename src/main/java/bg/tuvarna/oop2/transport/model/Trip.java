package bg.tuvarna.oop2.transport.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name = "trips")
public class Trip {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.EAGER)
    @JoinColumn(name = "company_id", nullable = false)
    private User company;

    @Enumerated(EnumType.STRING)
    @Column(name = "trip_type", nullable = false, length = 30)
    private TripType tripType;

    @Enumerated(EnumType.STRING)
    @Column(name = "transport_type", nullable = false, length = 30)
    private TransportType transportType;

    @Column(nullable = false, length = 120)
    private String origin;

    @Column(nullable = false, length = 120)
    private String destination;

    @Column(name = "departure_time", nullable = false)
    private LocalDateTime departureTime;

    @Column(name = "arrival_time", nullable = false)
    private LocalDateTime arrivalTime;

    @Column(name = "total_seats", nullable = false)
    private int totalSeats;

    @Column(name = "available_seats", nullable = false)
    private int availableSeats;

    @Column(name = "max_tickets_per_person", nullable = false)
    private int maxTicketsPerPerson;

    @Column(name = "ticket_price", nullable = false)
    private double ticketPrice;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private TripStatus status = TripStatus.ACTIVE;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    protected Trip() {
    }

    private Trip(Builder builder) {
        this.company = builder.company;
        this.tripType = builder.tripType;
        this.transportType = builder.transportType;
        this.origin = builder.origin;
        this.destination = builder.destination;
        this.departureTime = builder.departureTime;
        this.arrivalTime = builder.arrivalTime;
        this.totalSeats = builder.totalSeats;
        this.availableSeats = builder.totalSeats;
        this.maxTicketsPerPerson = builder.maxTicketsPerPerson;
        this.ticketPrice = builder.ticketPrice;
        this.status = builder.status;
        this.createdAt = LocalDateTime.now();
    }

    public static class Builder {
        private final User company;
        private final String origin;
        private final String destination;
        private final LocalDateTime departureTime;
        private final LocalDateTime arrivalTime;

        private TripType tripType = TripType.ONE_WAY;
        private TransportType transportType = TransportType.BUS;
        private int totalSeats = 50;
        private int maxTicketsPerPerson = 5;
        private double ticketPrice = 25.0;
        private TripStatus status = TripStatus.ACTIVE;

        public Builder(User company, String origin, String destination,
                       LocalDateTime departureTime, LocalDateTime arrivalTime) {
            this.company = Objects.requireNonNull(company, "Company is required");
            this.origin = Objects.requireNonNull(origin, "Origin is required");
            this.destination = Objects.requireNonNull(destination, "Destination is required");
            this.departureTime = Objects.requireNonNull(departureTime, "Departure time is required");
            this.arrivalTime = Objects.requireNonNull(arrivalTime, "Arrival time is required");
        }

        public Builder withTripType(TripType tripType) {
            this.tripType = tripType;
            return this;
        }

        public Builder withTransportType(TransportType transportType) {
            this.transportType = transportType;
            return this;
        }

        public Builder withTotalSeats(int totalSeats) {
            if (totalSeats <= 0) {
                throw new IllegalArgumentException("Total seats must be positive");
            }
            this.totalSeats = totalSeats;
            return this;
        }

        public Builder withMaxTicketsPerPerson(int maxTicketsPerPerson) {
            if (maxTicketsPerPerson <= 0) {
                throw new IllegalArgumentException("Max tickets per person must be positive");
            }
            this.maxTicketsPerPerson = maxTicketsPerPerson;
            return this;
        }

        public Builder withTicketPrice(double ticketPrice) {
            if (ticketPrice < 0) {
                throw new IllegalArgumentException("Ticket price cannot be negative");
            }
            this.ticketPrice = ticketPrice;
            return this;
        }

        public Builder withStatus(TripStatus status) {
            this.status = status;
            return this;
        }

        public Trip build() {
            if (!arrivalTime.isAfter(departureTime)) {
                throw new IllegalArgumentException("Arrival time must be after departure time");
            }
            return new Trip(this);
        }
    }

    public void reserveSeat() {
        if (availableSeats <= 0) {
            throw new IllegalStateException("No available seats for trip " + id);
        }
        this.availableSeats--;
    }

    public void releaseSeat() {
        if (availableSeats < totalSeats) {
            this.availableSeats++;
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public User getCompany() { return company; }
    public void setCompany(User company) { this.company = company; }

    public TripType getTripType() { return tripType; }
    public void setTripType(TripType tripType) { this.tripType = tripType; }

    public TransportType getTransportType() { return transportType; }
    public void setTransportType(TransportType transportType) { this.transportType = transportType; }

    public String getOrigin() { return origin; }
    public void setOrigin(String origin) { this.origin = origin; }

    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }

    public LocalDateTime getDepartureTime() { return departureTime; }
    public void setDepartureTime(LocalDateTime departureTime) { this.departureTime = departureTime; }

    public LocalDateTime getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(LocalDateTime arrivalTime) { this.arrivalTime = arrivalTime; }

    public int getTotalSeats() { return totalSeats; }
    public void setTotalSeats(int totalSeats) { this.totalSeats = totalSeats; }

    public int getAvailableSeats() { return availableSeats; }
    public void setAvailableSeats(int availableSeats) { this.availableSeats = availableSeats; }

    public int getMaxTicketsPerPerson() { return maxTicketsPerPerson; }
    public void setMaxTicketsPerPerson(int maxTicketsPerPerson) { this.maxTicketsPerPerson = maxTicketsPerPerson; }

    public double getTicketPrice() { return ticketPrice; }
    public void setTicketPrice(double ticketPrice) { this.ticketPrice = ticketPrice; }

    public TripStatus getStatus() { return status; }
    public void setStatus(TripStatus status) { this.status = status; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    @Override
    public String toString() {
        return origin + " -> " + destination + " (" + transportType.getDisplayName() + ", " + status.getDisplayName() + ")";
    }
}

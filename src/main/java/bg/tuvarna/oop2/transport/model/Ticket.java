package bg.tuvarna.oop2.transport.model;

import bg.tuvarna.oop2.transport.pattern.state.*;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name = "tickets", uniqueConstraints = {
        @UniqueConstraint(name = "uq_trip_seat", columnNames = {"trip_id", "seat_number"})
})
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.EAGER)
    @JoinColumn(name = "trip_id", nullable = false)
    private Trip trip;

    @ManyToOne(optional = false, fetch = FetchType.EAGER)
    @JoinColumn(name = "cashier_id", nullable = false)
    private User cashier;

    @ManyToOne(optional = false, fetch = FetchType.EAGER)
    @JoinColumn(name = "distributor_id", nullable = false)
    private User distributor;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "client_profile_id")
    private ClientProfile clientProfile;

    @Column(name = "buyer_name", nullable = false, length = 120)
    private String buyerName;

    @Column(name = "buyer_personal_id", nullable = false, length = 30)
    private String buyerPersonalId;

    @Column(name = "seat_number", nullable = false)
    private int seatNumber;

    @Column(nullable = false)
    private double price;

    @Column(name = "commission_amount", nullable = false)
    private double commissionAmount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private TicketStatus status = TicketStatus.AVAILABLE;

    @Column(name = "purchased_at", nullable = false)
    private LocalDateTime purchasedAt = LocalDateTime.now();

    @Transient
    private TicketState ticketState = new AvailableTicketState();

    protected Ticket() {
    }

    public Ticket(Trip trip, User cashier, User distributor, ClientProfile clientProfile,
                  String buyerName, String buyerPersonalId, int seatNumber, double price, double commissionAmount) {
        this.trip = Objects.requireNonNull(trip, "Trip is required");
        this.cashier = Objects.requireNonNull(cashier, "Cashier is required");
        this.distributor = Objects.requireNonNull(distributor, "Distributor is required");
        this.clientProfile = clientProfile;
        this.buyerName = Objects.requireNonNull(buyerName, "Buyer name is required");
        this.buyerPersonalId = Objects.requireNonNull(buyerPersonalId, "Buyer personal ID is required");
        this.seatNumber = seatNumber;
        this.price = price;
        this.commissionAmount = commissionAmount;
        this.purchasedAt = LocalDateTime.now();
        setTicketState(new AvailableTicketState());
    }

    @PostLoad
    private void syncStateFromStatus() {
        this.ticketState = switch (this.status) {
            case AVAILABLE -> new AvailableTicketState();
            case BOOKED -> new BookedTicketState();
            case SOLD -> new SoldTicketState();
            case CANCELLED -> new CancelledTicketState();
        };
    }

    public void setTicketState(TicketState state) {
        this.ticketState = Objects.requireNonNull(state, "TicketState cannot be null");
        this.status = state.getStatus();
    }

    public TicketState getTicketState() {
        if (ticketState == null) {
            syncStateFromStatus();
        }
        return ticketState;
    }

    public void book() {
        getTicketState().book(this);
    }

    public void buy() {
        getTicketState().buy(this);
    }

    public void cancel() {
        getTicketState().cancel(this);
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Trip getTrip() { return trip; }
    public void setTrip(Trip trip) { this.trip = trip; }

    public User getCashier() { return cashier; }
    public void setCashier(User cashier) { this.cashier = cashier; }

    public User getDistributor() { return distributor; }
    public void setDistributor(User distributor) { this.distributor = distributor; }

    public ClientProfile getClientProfile() { return clientProfile; }
    public void setClientProfile(ClientProfile clientProfile) { this.clientProfile = clientProfile; }

    public String getBuyerName() { return buyerName; }
    public void setBuyerName(String buyerName) { this.buyerName = buyerName; }

    public String getBuyerPersonalId() { return buyerPersonalId; }
    public void setBuyerPersonalId(String buyerPersonalId) { this.buyerPersonalId = buyerPersonalId; }

    public int getSeatNumber() { return seatNumber; }
    public void setSeatNumber(int seatNumber) { this.seatNumber = seatNumber; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public double getCommissionAmount() { return commissionAmount; }
    public void setCommissionAmount(double commissionAmount) { this.commissionAmount = commissionAmount; }

    public TicketStatus getStatus() { return status; }
    public void setStatus(TicketStatus status) {
        this.status = status;
        syncStateFromStatus();
    }

    public LocalDateTime getPurchasedAt() { return purchasedAt; }
    public void setPurchasedAt(LocalDateTime purchasedAt) { this.purchasedAt = purchasedAt; }
}

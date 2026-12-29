package bg.tuvarna.oop2.transport.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name = "ticket_allocations")
public class TicketAllocation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.EAGER)
    @JoinColumn(name = "trip_id", nullable = false)
    private Trip trip;

    @ManyToOne(optional = false, fetch = FetchType.EAGER)
    @JoinColumn(name = "distributor_id", nullable = false)
    private User distributor;

    @Column(name = "requested_quantity", nullable = false)
    private int requestedQuantity;

    @Column(name = "approved_quantity", nullable = false)
    private int approvedQuantity = 0;

    @Column(name = "sold_quantity", nullable = false)
    private int soldQuantity = 0;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private AllocationStatus status = AllocationStatus.PENDING;

    @Column(name = "requested_at", nullable = false)
    private LocalDateTime requestedAt = LocalDateTime.now();

    @Column(name = "confirmed_at")
    private LocalDateTime confirmedAt;

    protected TicketAllocation() {
    }

    public TicketAllocation(Trip trip, User distributor, int requestedQuantity) {
        this.trip = Objects.requireNonNull(trip, "Trip is required");
        this.distributor = Objects.requireNonNull(distributor, "Distributor is required");
        if (requestedQuantity <= 0) {
            throw new IllegalArgumentException("Requested quantity must be positive");
        }
        this.requestedQuantity = requestedQuantity;
        this.status = AllocationStatus.PENDING;
        this.requestedAt = LocalDateTime.now();
    }

    public int getRemainingApprovedTickets() {
        return Math.max(0, approvedQuantity - soldQuantity);
    }

    public void approve(int approvedQty) {
        if (approvedQty <= 0 || approvedQty > requestedQuantity) {
            throw new IllegalArgumentException("Approved quantity must be between 1 and requested quantity");
        }
        this.approvedQuantity = approvedQty;
        this.status = AllocationStatus.APPROVED;
        this.confirmedAt = LocalDateTime.now();
    }

    public void reject() {
        this.approvedQuantity = 0;
        this.status = AllocationStatus.REJECTED;
        this.confirmedAt = LocalDateTime.now();
    }

    public void recordSale() {
        if (soldQuantity >= approvedQuantity) {
            throw new IllegalStateException("Distributor has no remaining approved tickets for this trip.");
        }
        this.soldQuantity++;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Trip getTrip() { return trip; }
    public void setTrip(Trip trip) { this.trip = trip; }

    public User getDistributor() { return distributor; }
    public void setDistributor(User distributor) { this.distributor = distributor; }

    public int getRequestedQuantity() { return requestedQuantity; }
    public void setRequestedQuantity(int requestedQuantity) { this.requestedQuantity = requestedQuantity; }

    public int getApprovedQuantity() { return approvedQuantity; }
    public void setApprovedQuantity(int approvedQuantity) { this.approvedQuantity = approvedQuantity; }

    public int getSoldQuantity() { return soldQuantity; }
    public void setSoldQuantity(int soldQuantity) { this.soldQuantity = soldQuantity; }

    public AllocationStatus getStatus() { return status; }
    public void setStatus(AllocationStatus status) { this.status = status; }

    public LocalDateTime getRequestedAt() { return requestedAt; }
    public void setRequestedAt(LocalDateTime requestedAt) { this.requestedAt = requestedAt; }

    public LocalDateTime getConfirmedAt() { return confirmedAt; }
    public void setConfirmedAt(LocalDateTime confirmedAt) { this.confirmedAt = confirmedAt; }
}

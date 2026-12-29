package bg.tuvarna.oop2.transport.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name = "client_profiles")
public class ClientProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "full_name", nullable = false, length = 120)
    private String fullName;

    @Column(name = "personal_id", nullable = false, unique = true, length = 30)
    private String personalId;

    @Column(length = 120)
    private String email;

    @Column(length = 30)
    private String phone;

    @Column(nullable = false)
    private double honorarium;

    @Column(nullable = false)
    private double rating = 5.0;

    @Column(name = "rating_count", nullable = false)
    private int ratingCount = 0;

    @Column(length = 500)
    private String notes;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    protected ClientProfile() {
    }

    public ClientProfile(String fullName, String personalId, String email, String phone, double honorarium) {
        this.fullName = Objects.requireNonNull(fullName, "Full name is required");
        this.personalId = Objects.requireNonNull(personalId, "Personal ID is required");
        this.email = email;
        this.phone = phone;
        this.honorarium = honorarium;
        this.createdAt = LocalDateTime.now();
    }

    public void addRating(double score) {
        if (score < 1.0 || score > 5.0) {
            throw new IllegalArgumentException("Client rating must be between 1.0 and 5.0");
        }
        double total = this.rating * this.ratingCount + score;
        this.ratingCount++;
        this.rating = Math.round((total / this.ratingCount) * 100.0) / 100.0;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getPersonalId() { return personalId; }
    public void setPersonalId(String personalId) { this.personalId = personalId; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public double getHonorarium() { return honorarium; }
    public void setHonorarium(double honorarium) { this.honorarium = honorarium; }

    public double getRating() { return rating; }
    public void setRating(double rating) { this.rating = rating; }

    public int getRatingCount() { return ratingCount; }
    public void setRatingCount(int ratingCount) { this.ratingCount = ratingCount; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    @Override
    public String toString() {
        return fullName + " [" + personalId + "] (Rating: " + rating + ")";
    }
}

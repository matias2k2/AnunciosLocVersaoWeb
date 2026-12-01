package tinario9954.gmail.com.anunciosloc_server.Model;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter @NoArgsConstructor
@Entity
@Table(name = "user_positions",
       uniqueConstraints = @UniqueConstraint(name = "uk_position_user", columnNames = "user_id"))
public class UserPosition {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    private Double latitude;
    private Double longitude;

    @ElementCollection
    @CollectionTable(name = "user_position_ssids",
                     joinColumns = @JoinColumn(name = "position_id"))
    @Column(name = "ssid")
    private Set<String> visibleSsids = new HashSet<>();

    @Column(nullable = false)
    private LocalDateTime reportedAt = LocalDateTime.now();
}
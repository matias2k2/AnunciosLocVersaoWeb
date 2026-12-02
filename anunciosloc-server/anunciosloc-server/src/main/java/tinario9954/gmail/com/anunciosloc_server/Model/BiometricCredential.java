package tinario9954.gmail.com.anunciosloc_server.Model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tinario9954.gmail.com.anunciosloc_server.Enums.BiometricType;
import tinario9954.gmail.com.anunciosloc_server.Enums.SignatureAlgorithm;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "biometric_credentials",
       uniqueConstraints = @UniqueConstraint(name = "uk_bio_user_device", columnNames = {"user_id", "device_id"}))
public class BiometricCredential {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @Column(name = "device_id", nullable = false)
    private String deviceId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BiometricType type = BiometricType.FACE;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String publicKey;             // Base64 X.509

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private SignatureAlgorithm algorithm = SignatureAlgorithm.SHA256_WITH_ECDSA;

    @Column(nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    private LocalDateTime lastUsedAt;
    private LocalDateTime revokedAt;
}
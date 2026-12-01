package tinario9954.gmail.com.anunciosloc_server.Model;

import java.time.LocalDate;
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
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tinario9954.gmail.com.anunciosloc_server.Enums.VerificationStatus;

@Getter 
@Setter 
@NoArgsConstructor
@Entity
@Table(name = "identity_documents",
       uniqueConstraints = {
           @UniqueConstraint(name = "uk_doc_user", columnNames = "user_id"),
           @UniqueConstraint(name = "uk_doc_number", columnNames = "document_number")
       })
public class IdentityDocument {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @Column(name = "document_number", nullable = false, length = 20)
    private String documentNumber;        // ex.: 000123456LA042 (cifrar com AttributeConverter)

    @Column(nullable = false)
    private String fullName;

    private LocalDate birthDate;
    private String fatherName;
    private String motherName;
    private String birthPlace;            // naturalidade
    private LocalDate issueDate;
    private LocalDate expiryDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private VerificationStatus status = VerificationStatus.PENDING;

    private Double ocrConfidence;         // confiança média do OCR (0..1)

    @Column(nullable = false)
    private LocalDateTime extractedAt = LocalDateTime.now();

    private LocalDateTime verifiedAt;
}
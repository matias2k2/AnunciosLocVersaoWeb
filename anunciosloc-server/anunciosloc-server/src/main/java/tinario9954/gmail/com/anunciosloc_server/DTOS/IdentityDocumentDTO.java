package tinario9954.gmail.com.anunciosloc_server.DTOS;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tinario9954.gmail.com.anunciosloc_server.Enums.VerificationStatus;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class IdentityDocumentDTO {
    private Long id;
    private Long userId;
    private String documentNumber;
    private String fullName;

    private LocalDate birthDate;
    private String fatherName;
    private String motherName;
    private String birthPlace;
    private LocalDate issueDate;
    private LocalDate expiryDate;

    private VerificationStatus status;
    private Double ocrConfidence;
    private LocalDateTime extractedAt;
    private LocalDateTime verifiedAt;
}
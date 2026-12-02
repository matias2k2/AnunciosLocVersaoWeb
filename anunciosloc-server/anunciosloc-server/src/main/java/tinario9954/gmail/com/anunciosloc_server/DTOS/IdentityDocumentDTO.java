package tinario9954.gmail.com.anunciosloc_server.DTOS;

import java.time.LocalDate;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;
import tinario9954.gmail.com.anunciosloc_server.Enums.VerificationStatus;
import tinario9954.gmail.com.anunciosloc_server.Model.IdentityDocument;

@Getter
@Setter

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

    public IdentityDocumentDTO() {
    }

    public IdentityDocumentDTO(IdentityDocument doc) {
        this.userId = doc.getUser() != null ? doc.getUser().getId() : null;
        this.id = doc.getId();
        this.fullName = doc.getFullName();
        this.documentNumber = doc.getDocumentNumber();
        this.fatherName = doc.getFatherName();
        this.birthDate = doc.getBirthDate();
        this.birthPlace = doc.getBirthPlace();
        this.motherName = doc.getMotherName();
        this.expiryDate = doc.getExpiryDate();
        this.issueDate = doc.getIssueDate();
        this.ocrConfidence = doc.getOcrConfidence();
        this.status = doc.getStatus();
        this.verifiedAt = doc.getVerifiedAt();
        this.extractedAt = doc.getExtractedAt();
    }
}
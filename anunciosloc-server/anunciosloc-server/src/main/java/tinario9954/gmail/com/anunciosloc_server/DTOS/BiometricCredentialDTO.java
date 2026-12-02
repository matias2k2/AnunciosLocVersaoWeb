package tinario9954.gmail.com.anunciosloc_server.DTOS;

import java.time.LocalDateTime;


import lombok.Getter;
import lombok.Setter;
import tinario9954.gmail.com.anunciosloc_server.Enums.BiometricType;
import tinario9954.gmail.com.anunciosloc_server.Enums.SignatureAlgorithm;
import tinario9954.gmail.com.anunciosloc_server.Model.BiometricCredential;

@Getter
@Setter
public class BiometricCredentialDTO {
    private Long id;
    private Long userId;

    private String deviceId;

    private BiometricType type = BiometricType.FACE;

    private String publicKey;           // Base64 X.509

    private SignatureAlgorithm algorithm = SignatureAlgorithm.SHA256_WITH_ECDSA;

    private LocalDateTime createdAt;
    private LocalDateTime lastUsedAt;
    private LocalDateTime revokedAt;

    public BiometricCredentialDTO() {
    }

    public BiometricCredentialDTO(BiometricCredential c) {
        this.id = c.getId();
        this.userId = c.getUser() != null ? c.getUser().getId() : null;
        this.deviceId = c.getDeviceId();
        this.type = c.getType();
        this.publicKey = c.getPublicKey();
        this.algorithm = c.getAlgorithm();
        this.createdAt = c.getCreatedAt();
        this.lastUsedAt = c.getLastUsedAt();
        this.revokedAt = c.getRevokedAt();
    }
}
package tinario9954.gmail.com.anunciosloc_server.DTOS;

import java.time.LocalDateTime;


import lombok.Getter;
import lombok.Setter;
import tinario9954.gmail.com.anunciosloc_server.Enums.BiometricType;

@Getter
@Setter

public class BiometricCredentialDTO {
    private Long id;
    private Long userId;

    
    private String deviceId;

    private BiometricType type = BiometricType.FACE;

  
    private String publicKey;           // Base64 X.509

    private String algorithm = "SHA256withECDSA";

    private LocalDateTime createdAt;
    private LocalDateTime lastUsedAt;
    private LocalDateTime revokedAt;
}
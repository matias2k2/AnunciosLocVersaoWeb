package tinario9954.gmail.com.anunciosloc_server.DTOS;

import java.time.LocalDateTime;


import lombok.Getter;
import lombok.Setter;
import tinario9954.gmail.com.anunciosloc_server.Model.UserSession;

@Getter
@Setter
public class UserSessionDTO {
    private String sessionId;
    private Long userId;
    private LocalDateTime createdAt;
    private LocalDateTime expiresAt;
    private LocalDateTime revokedAt;

    public UserSessionDTO() {
}

public UserSessionDTO(UserSession session) {
    this.sessionId = session.getSessionId();
    this.userId = session.getUser() != null ? session.getUser().getId() : null;
    this.createdAt = session.getCreatedAt();
    this.expiresAt = session.getExpiresAt();
    this.revokedAt = session.getRevokedAt();
}
}

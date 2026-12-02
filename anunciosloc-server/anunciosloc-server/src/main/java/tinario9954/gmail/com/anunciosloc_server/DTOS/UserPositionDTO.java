package tinario9954.gmail.com.anunciosloc_server.DTOS;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;


import lombok.Getter;

import lombok.Setter;
import tinario9954.gmail.com.anunciosloc_server.Model.UserPosition;

@Getter
@Setter

public class UserPositionDTO {
    private Long id;
    private Long userId;
    private Double latitude;
    private Double longitude;

    private Set<String> visibleSsids = new HashSet<>();
    private LocalDateTime reportedAt;
    public UserPositionDTO() {
}

public UserPositionDTO(UserPosition position) {
    this.id = position.getId();
    this.userId = position.getUser() != null ? position.getUser().getId() : null;
    this.latitude = position.getLatitude();
    this.longitude = position.getLongitude();
    this.visibleSsids = new HashSet<>(position.getVisibleSsids());
    this.reportedAt = position.getReportedAt();
}
}
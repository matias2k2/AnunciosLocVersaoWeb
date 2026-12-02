package tinario9954.gmail.com.anunciosloc_server.DTOS;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserPositionDTO {
    private Long id;
    private Long userId;
    private Double latitude;
    private Double longitude;

    private Set<String> visibleSsids = new HashSet<>();
    private LocalDateTime reportedAt;
}
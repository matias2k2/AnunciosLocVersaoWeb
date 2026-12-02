package tinario9954.gmail.com.anunciosloc_server.DTOS;

import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;
import tinario9954.gmail.com.anunciosloc_server.Enums.LocationType;
import tinario9954.gmail.com.anunciosloc_server.Model.Location;

@Getter
@Setter

public class LocationDTO {
    private Long id;
    private String name;
    private LocationType type;
    private Long createdById;
    private LocalDateTime createdAt;

    public LocationDTO(Location location) {
    this.id = location.getId();
    this.name = location.getName();
    this.type = location.getType();
    this.createdById = location.getCreatedBy() != null ? location.getCreatedBy().getId() : null;
    this.createdAt = location.getCreatedAt();
    }
}
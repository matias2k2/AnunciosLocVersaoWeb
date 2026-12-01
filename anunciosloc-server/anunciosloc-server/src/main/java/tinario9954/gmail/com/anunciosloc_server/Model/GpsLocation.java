package tinario9954.gmail.com.anunciosloc_server.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import tinario9954.gmail.com.anunciosloc_server.Enums.LocationType;

@Getter 
@Setter
@Entity
@Table(name = "gps_locations")
@PrimaryKeyJoinColumn(name = "location_id")
public class GpsLocation extends Location {
    @Column(nullable = false) private Double latitude;
    @Column(nullable = false) private Double longitude;
    @Column(nullable = false) private Double radiusMeters;

    public GpsLocation() { setType(LocationType.GPS); }
}
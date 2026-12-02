package tinario9954.gmail.com.anunciosloc_server.DTOS;
import lombok.Getter;
import lombok.Setter;
import tinario9954.gmail.com.anunciosloc_server.Enums.LocationType;
import tinario9954.gmail.com.anunciosloc_server.Model.GpsLocation;


@Getter
@Setter
public class GpsLocationDTO extends LocationDTO {

    private Double latitude;
    private Double longitude;
    private Double radiusMeters;

    {
        setType(LocationType.GPS);
    }

   
    /* 
    public GpsLocationDTO (GpsLocation l) {
        setId(l.getId());
        setName(l.getName());
        setType(l.getType());
        setCreatedById(l.getCreatedBy() != null ? l.getCreatedBy().getId() : null);
        setCreatedAt(l.getCreatedAt());
        this.latitude = l.getLatitude();
        this.longitude = l.getLongitude();
        this.radiusMeters = l.getRadiusMeters();
    }
    */
    public GpsLocationDTO(GpsLocation location) {
    super(location);
    this.latitude = location.getLatitude();
    this.longitude = location.getLongitude();
    this.radiusMeters = location.getRadiusMeters();
}
}
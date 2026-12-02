package tinario9954.gmail.com.anunciosloc_server.DTOS;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tinario9954.gmail.com.anunciosloc_server.Enums.LocationType;

@Getter
@Setter
@NoArgsConstructor
public class GpsLocationDTO extends LocationDTO {

  
    private Double latitude;
    private Double longitude;
    private Double radiusMeters;

    {
        setType(LocationType.GPS);
    }
}
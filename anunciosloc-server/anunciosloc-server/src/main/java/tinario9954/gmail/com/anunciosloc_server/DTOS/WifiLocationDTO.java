package tinario9954.gmail.com.anunciosloc_server.DTOS;

import java.util.HashSet;
import java.util.Set;
import lombok.Getter;
import lombok.Setter;
import tinario9954.gmail.com.anunciosloc_server.Enums.LocationType;
import tinario9954.gmail.com.anunciosloc_server.Model.WifiLocation;

@Getter
@Setter
public class WifiLocationDTO extends LocationDTO {

    private Set<String> ssids = new HashSet<>();

    {
        setType(LocationType.WIFI);
    }

public WifiLocationDTO(WifiLocation location) {
    super(location);
    this.ssids = new HashSet<>(location.getSsids());
}
}
package tinario9954.gmail.com.anunciosloc_server.DTOS;

import java.util.HashSet;
import java.util.Set;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tinario9954.gmail.com.anunciosloc_server.Enums.LocationType;

@Getter
@Setter
@NoArgsConstructor
public class WifiLocationDTO extends LocationDTO {

    private Set<String> ssids = new HashSet<>();

    {
        setType(LocationType.WIFI);
    }
}
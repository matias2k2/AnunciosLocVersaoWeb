package tinario9954.gmail.com.anunciosloc_server.Model;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.Setter;
import tinario9954.gmail.com.anunciosloc_server.Enums.LocationType;

@Getter 
@Setter
@Entity
@Table(name = "wifi_locations")
@PrimaryKeyJoinColumn(name = "location_id")
public class WifiLocation extends Location {
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "wifi_location_ssids",
                     joinColumns = @JoinColumn(name = "location_id"),
                     uniqueConstraints = @UniqueConstraint(columnNames = {"location_id", "ssid"}))
    @Column(name = "ssid", nullable = false)
    private Set<String> ssids = new HashSet<>();

    public WifiLocation() { setType(LocationType.WIFI); }
}
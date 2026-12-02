package tinario9954.gmail.com.anunciosloc_server.Model;

import java.time.LocalDateTime;

import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter 
@Embeddable
public class TimeWindow {
    private LocalDateTime startTime;
    private LocalDateTime endTime;
}
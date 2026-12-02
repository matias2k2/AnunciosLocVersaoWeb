package tinario9954.gmail.com.anunciosloc_server.DTOS;

import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;
import tinario9954.gmail.com.anunciosloc_server.Model.TimeWindow;

@Getter
@Setter
public class TimeWindowDTO {
    private LocalDateTime startTime;
    private LocalDateTime endTime;

    public TimeWindowDTO() {
    }

    public TimeWindowDTO(TimeWindow timeWindow) {
        this.startTime = timeWindow.getStartTime();
        this.endTime = timeWindow.getEndTime();
    }
}
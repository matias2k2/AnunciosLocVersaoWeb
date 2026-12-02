package tinario9954.gmail.com.anunciosloc_server.DTOS;

import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tinario9954.gmail.com.anunciosloc_server.Enums.DeliveryMode;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MessageDTO {
    private Long id;
    private String title;
    private String content;

    private Long senderId;
    private String senderUsername;
    private Long locationId;
    private String locationName;
    private PolicyDTO policy;
    private DeliveryMode deliveryMode;

    private LocalDateTime publishedAt;
    private LocalDateTime removedAt;

    private String signature;
}
package tinario9954.gmail.com.anunciosloc_server.DTOS;

import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;
import tinario9954.gmail.com.anunciosloc_server.Enums.DeliveryMode;
import tinario9954.gmail.com.anunciosloc_server.Model.Message;

@Getter
@Setter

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

    public MessageDTO() {
}

public MessageDTO(Message message) {
    this.id = message.getId();
    this.title = message.getTitle();
    this.content = message.getContent();
    this.senderId = message.getSender() != null ? message.getSender().getId() : null;
    this.senderUsername = message.getSender() != null ? message.getSender().getUsername() : null;
    this.locationId = message.getLocation() != null ? message.getLocation().getId() : null;
    this.locationName = message.getLocation() != null ? message.getLocation().getName() : null;
    this.policy = message.getPolicy() != null ? new PolicyDTO(message.getPolicy()) : null;
    this.deliveryMode = message.getDeliveryMode();
    this.publishedAt = message.getPublishedAt();
    this.removedAt = message.getRemovedAt();
    this.signature = message.getSignature();
}
}
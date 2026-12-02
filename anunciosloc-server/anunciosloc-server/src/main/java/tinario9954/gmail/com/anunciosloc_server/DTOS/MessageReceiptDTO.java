package tinario9954.gmail.com.anunciosloc_server.DTOS;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MessageReceiptDTO {
    private Long id;
    private Long userId;
    private Long messageId;
    private String messageTitle;
    private LocalDateTime notifiedAt;
    private LocalDateTime receivedAt;   // null = ainda não recebida
}
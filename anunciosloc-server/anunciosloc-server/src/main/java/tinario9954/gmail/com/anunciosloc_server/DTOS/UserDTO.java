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
public class UserDTO {
    private Long id;
    private String username;
    private String password;

    private boolean enabled = true;
    private LocalDateTime criadoEm;
}
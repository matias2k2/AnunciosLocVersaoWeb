package tinario9954.gmail.com.anunciosloc_server.DTOS;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PerfilDTO {
    private Long id;
    private Long userId;

    
    private Long keyId;

    private String keyName;

   
    private String value;
}
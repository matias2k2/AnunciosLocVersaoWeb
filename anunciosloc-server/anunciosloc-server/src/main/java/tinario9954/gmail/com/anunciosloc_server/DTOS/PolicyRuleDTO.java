package tinario9954.gmail.com.anunciosloc_server.DTOS;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PolicyRuleDTO {
    private Long id;

    private Long keyId;

    private String keyName;

    
    private String value;
}
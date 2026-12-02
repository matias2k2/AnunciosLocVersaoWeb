package tinario9954.gmail.com.anunciosloc_server.DTOS;

import java.util.ArrayList;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tinario9954.gmail.com.anunciosloc_server.Enums.PolicyType;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PolicyDTO {
    private Long id;

    // WHITELIST com lista vazia = todos recebem
   
    private PolicyType type;

    
    private List<PolicyRuleDTO> rules = new ArrayList<>();

   
    private TimeWindowDTO timeWindow;
}
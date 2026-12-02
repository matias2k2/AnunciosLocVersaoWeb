package tinario9954.gmail.com.anunciosloc_server.DTOS;

import java.util.ArrayList;
import java.util.List;
import lombok.Getter;
import lombok.Setter;
import tinario9954.gmail.com.anunciosloc_server.Enums.PolicyType;
import tinario9954.gmail.com.anunciosloc_server.Model.Policy;

@Getter
@Setter

public class PolicyDTO {
    private Long id;

    // WHITELIST com lista vazia = todos recebem
   
    private PolicyType type;

    
    private List<PolicyRuleDTO> rules = new ArrayList<>();

   
    private TimeWindowDTO timeWindow;

    public PolicyDTO() {
}

public PolicyDTO(Policy policy) {
    this.id = policy.getId();
    this.type = policy.getType();
    this.rules = policy.getRules().stream()
            .map(PolicyRuleDTO::new)
            .collect(java.util.stream.Collectors.toList());
    this.timeWindow = policy.getTimeWindow() != null
            ? new TimeWindowDTO(policy.getTimeWindow())
            : null;
}
}
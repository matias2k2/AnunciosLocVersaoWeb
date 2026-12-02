package tinario9954.gmail.com.anunciosloc_server.DTOS;

import lombok.Getter;

import lombok.Setter;
import tinario9954.gmail.com.anunciosloc_server.Model.PolicyRule;

@Getter
@Setter
public class PolicyRuleDTO {
    private Long id;
    private Long keyId;
    private String keyName;
    private String value;

    public PolicyRuleDTO() {
    }

    public PolicyRuleDTO(PolicyRule rule) {
        this.keyId = rule.getKey() != null ? rule.getKey().getId() : null;
        this.id = rule.getId();
        this.value = rule.getValue();
        this.keyName = rule.getKey() != null ? rule.getKey().getName() : null;
    }
    }
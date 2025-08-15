package ManagementSystem.fpt.Responses.att;
import lombok.*;
import org.springframework.stereotype.Component;

@Component
@Data
public class AttributeValueResponse {
    private Long id;
    private String value;
    private String attributeName;
}
package ManagementSystem.fpt.Responses.att;

import lombok.*;
import org.springframework.stereotype.Component;

@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Component
public class ProductAttributeValueDTO {
    private Long id;
    private String attributeName;
    private String attributeValue;

    // getters/setters
}
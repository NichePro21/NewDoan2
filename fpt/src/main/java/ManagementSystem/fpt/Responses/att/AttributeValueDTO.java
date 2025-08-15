package ManagementSystem.fpt.Responses.att;

import lombok.*;
import org.springframework.stereotype.Component;

@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Component
public class AttributeValueDTO {
    private Long id;
    private String value;

}
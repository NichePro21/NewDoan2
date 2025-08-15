package ManagementSystem.fpt.Requests.attribute;
import lombok.*;
@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AttributeValueDTO {
    private Long attributeId;
    private String attributeName; // optional
    private String value;
}
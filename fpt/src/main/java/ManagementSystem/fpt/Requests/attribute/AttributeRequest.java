package ManagementSystem.fpt.Requests.attribute;
import lombok.*;

import java.util.List;

@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AttributeRequest {
    private String name;
    private List<String> values;
}

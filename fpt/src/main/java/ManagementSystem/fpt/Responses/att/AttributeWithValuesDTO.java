package ManagementSystem.fpt.Responses.att;

import lombok.*;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Component
public class AttributeWithValuesDTO {
    private Long attributeId;
    private String name;
    private List<AttributeValueDTO> values = new ArrayList<>();

    public AttributeWithValuesDTO(Long attributeId, String name) {
        this.attributeId = attributeId;
        this.name = name;
        this.values = new ArrayList<>(); // ✅ Khởi tạo tránh null
    }
}


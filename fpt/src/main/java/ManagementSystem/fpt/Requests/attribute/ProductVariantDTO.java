package ManagementSystem.fpt.Requests.attribute;
import lombok.*;

import java.util.List;

@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProductVariantDTO {
    private Double price;
    private Double capitalPrice;
    private Long stock;
    private List<AttributeValueDTO> attributeValues;
}

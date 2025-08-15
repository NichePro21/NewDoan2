package ManagementSystem.fpt.Responses.att;

import org.springframework.stereotype.Component;
import lombok.*;

import java.util.List;

@Component
@Data
public class ProductVariantResponse {
    private Long id;
    private double price;
    private double capitalPrice;
    private Long stock;
    private List<AttributeValueResponse> attributeValues;
}
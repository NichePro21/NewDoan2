package ManagementSystem.fpt.Responses.att;

import ManagementSystem.fpt.Models.Brand;
import ManagementSystem.fpt.Models.Category;
import ManagementSystem.fpt.Requests.attribute.ProductVariantDTO;
import ManagementSystem.fpt.Util.ProductType;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.*;
import org.springframework.stereotype.Component;

import java.util.List;
@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Component
public class ProductResponseDTO {
    private Long id;
    private String name;
    private Double price;
    private Double capitalPrice;
    private Long stock;
    private Long maxStock;
    private Long minStock;
    private String description;
    private String note;
    private ProductType type;

    private Brand brand;
    private Category category;
    private List<ProductResponseDTO> variants;
    private List<ProductAttributeValueDTO> attributeValues;



    // Getters & Setters
}
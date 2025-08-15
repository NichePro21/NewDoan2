package ManagementSystem.fpt.Models.attributes;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;


@Entity
@Table(name = "variant_attribute_values", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"product_variant_id", "attribute_value_id"})
})
@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VariantAttributeValue {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "product_variant_id", nullable = false)
    @JsonBackReference
    private ProductVariant variant;

    @ManyToOne
    @JoinColumn(name = "attribute_value_id", nullable = false)
    @JsonBackReference
    private AttributeValue attributeValue;
}

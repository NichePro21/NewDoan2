package ManagementSystem.fpt.Repositories.Properties;

import ManagementSystem.fpt.Models.Product;
import ManagementSystem.fpt.Models.attributes.ProductVariant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductVariantRepository extends JpaRepository<ProductVariant, Long> {
    void deleteByProduct(Product product);
}

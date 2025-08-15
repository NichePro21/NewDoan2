package ManagementSystem.fpt.Repositories.Properties;

import ManagementSystem.fpt.Models.attributes.ProductAttributeValue;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductAttributeValueRepository extends JpaRepository<ProductAttributeValue, Long> {
}

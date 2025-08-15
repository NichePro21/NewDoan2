package ManagementSystem.fpt.Repositories;

import ManagementSystem.fpt.Models.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {
    Optional<Product> findById(Long id);
    List<Product> findByParentIsNull();
    boolean existsBySku(String sku);
    boolean existsByBarcode(String barcode);
}
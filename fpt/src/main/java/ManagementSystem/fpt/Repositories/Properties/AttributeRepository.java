package ManagementSystem.fpt.Repositories.Properties;

import ManagementSystem.fpt.Models.attributes.Attribute;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AttributeRepository extends JpaRepository<Attribute, Long> {
    Optional<Attribute> findByName(String name);
    boolean existsByName(String name);
}

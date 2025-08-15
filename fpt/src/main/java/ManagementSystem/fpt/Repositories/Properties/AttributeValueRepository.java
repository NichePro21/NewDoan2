package ManagementSystem.fpt.Repositories.Properties;

import ManagementSystem.fpt.Models.attributes.Attribute;
import ManagementSystem.fpt.Models.attributes.AttributeValue;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AttributeValueRepository extends JpaRepository<AttributeValue, Long> {
    Optional<AttributeValue> findByAttributeAndValue(Attribute attribute, String value);
    Optional<AttributeValue> findByValueAndAttribute(String value, Attribute attribute);
}
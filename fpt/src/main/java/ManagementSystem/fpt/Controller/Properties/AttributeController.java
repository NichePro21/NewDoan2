package ManagementSystem.fpt.Controller.Properties;

import ManagementSystem.fpt.Models.Product;
import ManagementSystem.fpt.Models.attributes.Attribute;
import ManagementSystem.fpt.Models.attributes.AttributeValue;
import ManagementSystem.fpt.Models.attributes.ProductVariant;
import ManagementSystem.fpt.Models.attributes.VariantAttributeValue;
import ManagementSystem.fpt.Repositories.ProductRepository;
import ManagementSystem.fpt.Requests.attribute.AttributeDTO;
import ManagementSystem.fpt.Responses.att.AttributeValueDTO;
import ManagementSystem.fpt.Responses.att.AttributeWithValuesDTO;
import ManagementSystem.fpt.Services.ProductService;
import ManagementSystem.fpt.Services.Properties.AttributeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/attributes")
@CrossOrigin("*")
public class AttributeController {

    @Autowired
    private AttributeService attributeService;
    @Autowired
    private ProductService productService;
    @Autowired
    private ProductRepository productRepository;

    @GetMapping
    public ResponseEntity<?> getAll() {
        return ResponseEntity.ok(attributeService.getAllAttributes());
    }
//    @GetMapping("/{productId}")
//    public ResponseEntity<?> getAttributesByProductId(@PathVariable Long productId) {
//        List<AttributeDTO> attributes = productService.getAttributesByProductId(productId);
//        return ResponseEntity.ok(Map.of("productId", productId, "attributes", attributes));
//    }
//    @GetMapping("/by-product/{productId}")
//    public ResponseEntity<List<AttributeWithValuesDTO>> getAttributesByProduct(@PathVariable Long productId) {
//        Optional<Product> productOpt = productRepository.findById(productId);
//        if (productOpt.isEmpty()) {
//            return ResponseEntity.notFound().build();
//        }
//
//        Product product = productOpt.get();
//        List<ProductVariant> variants = product.getVariants();
//
//        Map<Long, AttributeWithValuesDTO> attributeMap = new HashMap<>();
//
//        for (ProductVariant variant : variants) {
//            for (VariantAttributeValue vav : variant.getAttributeValues()) {
//                Attribute attribute = vav.getAttributeValue().getAttribute();
//                AttributeValue attrVal = vav.getAttributeValue();
//
//                attributeMap.putIfAbsent(attribute.getId(),
//                        new AttributeWithValuesDTO(attribute.getId(), attribute.getName()));
//
//                AttributeWithValuesDTO dto = attributeMap.get(attribute.getId());
//
//                boolean alreadyAdded = dto.getValues().stream()
//                        .anyMatch(v -> v.getId().equals(attrVal.getId()));
//
//                if (!alreadyAdded) {
//                    dto.getValues().add(new AttributeValueDTO(attrVal.getId(), attrVal.getValue()));
//                }
//            }
//        }
//
//        return ResponseEntity.ok(new ArrayList<>(attributeMap.values()));
//    }
    @PostMapping
    public ResponseEntity<?> create(@RequestBody AttributeDTO dto) {
        try {
            return ResponseEntity.ok(attributeService.createAttribute(dto));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody AttributeDTO dto) {
        return ResponseEntity.ok(attributeService.updateAttribute(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        attributeService.deleteAttribute(id);
        return ResponseEntity.ok("Xóa thành công");
    }
}

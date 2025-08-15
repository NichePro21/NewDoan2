package ManagementSystem.fpt.Controller;

import ManagementSystem.fpt.Models.Product;
import ManagementSystem.fpt.Requests.ProductRequest;
import ManagementSystem.fpt.Responses.ApiResponse;
import ManagementSystem.fpt.Responses.att.ProductResponseDTO;
import ManagementSystem.fpt.Services.ProductService;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.apache.commons.io.FilenameUtils;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/products")
public class ProductController extends ApiController {

    @Autowired
    private ProductService productService;

    @Autowired
    private ApiResponse apiResponse;
    private final ObjectMapper objectMapper;
    public ProductController(ProductService productService, ObjectMapper objectMapper) {
        this.productService = productService;
        this.objectMapper = objectMapper;
    }
@PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
public ResponseEntity<?> createProduct(
        @RequestPart("product") String productJson,
        @RequestPart(value = "parentImage", required = false) MultipartFile parentImage,
        @RequestPart(value = "variantImages", required = false) List<MultipartFile> variantImageFiles,
        @RequestParam(value = "variantKeys", required = false) List<String> variantKeys // key cho từng ảnh biến thể
) {
    try {
        // 1. Parse JSON sang ProductRequest
        ProductRequest request = objectMapper.readValue(productJson, ProductRequest.class);

        // 2. Chuẩn bị map ảnh biến thể
        Map<String, MultipartFile> variantImages = new HashMap<>();
        if (variantImageFiles != null && variantKeys != null && variantImageFiles.size() == variantKeys.size()) {
            for (int i = 0; i < variantKeys.size(); i++) {
                variantImages.put(variantKeys.get(i), variantImageFiles.get(i));
            }
        }

        // 3. Gọi service
        Product savedProduct = productService.createProduct(request, parentImage, variantImages);

        return ResponseEntity.ok(savedProduct);

    } catch (IOException e) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body("Lỗi định dạng JSON sản phẩm: " + e.getMessage());
    } catch (RuntimeException e) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body("Lỗi xử lý dữ liệu: " + e.getMessage());
    } catch (Exception e) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Lỗi không xác định: " + e.getMessage());
    }
}
    @PostMapping(value = "/json", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> createProductJsonOnly(
            @RequestPart("product") String productJson,
            @RequestPart(value = "parentImage", required = false) MultipartFile parentImage,
            @RequestPart(value = "variantImages", required = false) List<MultipartFile> variantImageFiles,
            @RequestParam(value = "variantKeys", required = false) List<String> variantKeys // key cho từng ảnh biến thể
    ) {
        try {
            // 1. Parse JSON sang ProductRequest
            ProductRequest request = objectMapper.readValue(productJson, ProductRequest.class);

            // 2. Chuẩn bị map ảnh biến thể
            Map<String, MultipartFile> variantImages = new HashMap<>();
            if (variantImageFiles != null && variantKeys != null && variantImageFiles.size() == variantKeys.size()) {
                for (int i = 0; i < variantKeys.size(); i++) {
                    variantImages.put(variantKeys.get(i), variantImageFiles.get(i));
                }
            }

            // 3. Gọi service
            Product savedProduct = productService.createProduct(request, parentImage, variantImages);

            return ResponseEntity.ok(savedProduct);

        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Lỗi định dạng JSON sản phẩm: " + e.getMessage());
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Lỗi xử lý dữ liệu: " + e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Lỗi không xác định: " + e.getMessage());
        }
    }


    private String toSlug(String input) {
        String normalized = Normalizer.normalize(input, Normalizer.Form.NFD);
        String slug = normalized.replaceAll("\\p{M}", "").toLowerCase().replaceAll("[^a-z0-9]+", "-");
        return slug.replaceAll("^-|-$", "");
    }
    @GetMapping
    public ResponseEntity<List<Product>> getAllProduct() {
        List<Product> products = productService.getAllProduct();
        return ResponseEntity.ok(products);
    }
//    @GetMapping
//    public ResponseEntity<?> getAllProducts() {
//        try {
//            List<ProductResponseDTO> products = productService.getAllProducts();
//            return apiResponse.ok("Fetched all products", products);
//        } catch (Exception e) {
//            return apiResponse.failure("Failed to fetch products: " + e.getMessage(), null, HttpStatus.INTERNAL_SERVER_ERROR.value());
//        }
//    }
//
//    @GetMapping("/{id}")
//    public ResponseEntity<?> getProductById(@PathVariable Long id) {
//        try {
//            ProductResponseDTO product = productService.getProductById(id);
//            return apiResponse.ok("Fetched product successfully", product);
//        } catch (Exception e) {
//            return apiResponse.failure("Product not found: " + e.getMessage(), null, 404);
//        }
//    }
//
//    @PutMapping("/{id}")
//    public ResponseEntity<?> updateProduct(@PathVariable Long id, @RequestBody ProductRequest product) {
//        try {
//            Product updatedProduct = productService.updateProduct(id, product);
//            return apiResponse.ok("Product updated successfully", updatedProduct);
//        } catch (Exception e) {
//            return apiResponse.failure("Failed to update product: " + e.getMessage());
//        }
//    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable Long id) {
        try {
            productService.deleteProduct(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return apiResponse.failure("Failed to delete product: " + e.getMessage());
        }
    }

}

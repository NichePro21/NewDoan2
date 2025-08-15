package ManagementSystem.fpt.Controller;

import ManagementSystem.fpt.Models.Brand;
import ManagementSystem.fpt.Responses.ApiResponse;
import ManagementSystem.fpt.Services.BrandService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/brands")
public class BrandController {

    @Autowired
    private BrandService brandService;

    @Autowired
    private ApiResponse apiResponse;

    // Tạo mới thương hiệu
    @PostMapping
    public ResponseEntity<?> createBrand(@RequestBody Brand brand) {
        try {

            Brand createdBrand = brandService.createBrand(brand);
            return apiResponse.ok("Brand created successfully", createdBrand);
        } catch (Exception e) {
            return apiResponse.failure("Failed to create brand: " + e.getMessage(), null, HttpStatus.BAD_REQUEST.value());
        }
    }

    // Lấy tất cả thương hiệu
    @GetMapping
    public ResponseEntity<?> getAllBrands() {
        try {
            List<Brand> brands = brandService.getAllBrands();
            return apiResponse.ok("Brands retrieved successfully", brands);
        } catch (Exception e) {
            return apiResponse.failure("Failed to retrieve brands: " + e.getMessage(), null, HttpStatus.INTERNAL_SERVER_ERROR.value());
        }
    }

    // Lấy thương hiệu theo ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getBrandById(@PathVariable Long id) {
        try {
            Brand brand = brandService.getBrandById(id);
            return apiResponse.ok("Brand retrieved successfully", brand);
        } catch (Exception e) {
            return apiResponse.failure("Failed to retrieve brand: " + e.getMessage(), null, HttpStatus.NOT_FOUND.value());
        }
    }

    // Cập nhật thương hiệu theo ID
    @PutMapping("/{id}")
    public ResponseEntity<?> updateBrand(@PathVariable Long id, @RequestBody Brand brand) {
        try {
            Brand updatedBrand = brandService.updateBrand(id, brand);
            return apiResponse.ok("Brand updated successfully", updatedBrand);
        } catch (Exception e) {
            return apiResponse.failure("Failed to update brand: " + e.getMessage(), null, HttpStatus.BAD_REQUEST.value());
        }
    }

    // Xóa thương hiệu theo ID
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteBrand(@PathVariable Long id) {
        try {
            brandService.deleteBrand(id);
            return apiResponse.ok("Brand deleted successfully", null);
        } catch (Exception e) {
            return apiResponse.failure("Failed to delete brand: " + e.getMessage(), null, HttpStatus.BAD_REQUEST.value());
        }
    }
}

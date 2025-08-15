package ManagementSystem.fpt.Controller;

import ManagementSystem.fpt.Models.Category;
import ManagementSystem.fpt.Responses.ApiResponse;
import ManagementSystem.fpt.Services.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private ApiResponse apiResponse;

    // Tạo mới danh mục
    @PostMapping
    public ResponseEntity<?> createCategory(@RequestBody Category category) {
        try {
            Category createdCategory = categoryService.createCategory(category);
            return apiResponse.ok("Category created successfully", createdCategory);
        } catch (Exception e) {
            return apiResponse.failure("Failed to create category: " + e.getMessage(), null, HttpStatus.BAD_REQUEST.value());
        }
    }

    // Lấy tất cả danh mục
    @GetMapping
    public ResponseEntity<?> getAllCategories() {
        try {
            List<Category> categories = categoryService.getAllCategories();
            return apiResponse.ok("Categories retrieved successfully", categories);
        } catch (Exception e) {
            return apiResponse.failure("Failed to retrieve categories: " + e.getMessage(), null, HttpStatus.INTERNAL_SERVER_ERROR.value());
        }
    }

    // Lấy danh mục theo ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getCategoryById(@PathVariable Long id) {
        try {
            Category category = categoryService.getCategoryById(id);
            return apiResponse.ok("Category retrieved successfully", category);
        } catch (Exception e) {
            return apiResponse.failure("Failed to retrieve category: " + e.getMessage(), null, HttpStatus.NOT_FOUND.value());
        }
    }

    // Cập nhật danh mục theo ID
    @PutMapping("/{id}")
    public ResponseEntity<?> updateCategory(@PathVariable Long id, @RequestBody Category category) {
        try {
            Category updatedCategory = categoryService.updateCategory(id, category);
            return apiResponse.ok("Category updated successfully", updatedCategory);
        } catch (Exception e) {
            return apiResponse.failure("Failed to update category: " + e.getMessage(), null, HttpStatus.BAD_REQUEST.value());
        }
    }

    // Xóa danh mục theo ID
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCategory(@PathVariable Long id) {
        try {
            categoryService.deleteCategory(id);
            return apiResponse.ok("Category deleted successfully", null);
        } catch (Exception e) {
            return apiResponse.failure("Failed to delete category: " + e.getMessage(), null, HttpStatus.BAD_REQUEST.value());
        }
    }
}

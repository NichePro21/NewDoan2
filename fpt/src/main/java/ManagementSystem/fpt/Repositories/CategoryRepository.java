package ManagementSystem.fpt.Repositories;

import ManagementSystem.fpt.Models.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
    // Có thể thêm các phương thức truy vấn tùy chỉnh nếu cần
}

package ManagementSystem.fpt.Services;

import ManagementSystem.fpt.Models.Brand;
import ManagementSystem.fpt.Repositories.BrandRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class BrandService {

    @Autowired
    private BrandRepository brandRepository;

    // Tạo mới thương hiệu
    @Transactional
    public Brand createBrand(Brand brand) {
        if (isBrandNameExists(brand.getName())) {
            throw new RuntimeException("Brand name already exists");
        }
        return brandRepository.save(brand);
    }
    private boolean isBrandNameExists(String name) {
        return brandRepository.findByName(name).isPresent();
    }

    // Lấy tất cả thương hiệu
    public List<Brand> getAllBrands() {
        return brandRepository.findAll();
    }

    // Lấy thương hiệu theo ID
    public Brand getBrandById(Long id) {
        return brandRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Brand not found with id: " + id));
    }

    // Cập nhật thương hiệu theo ID
    @Transactional
    public Brand updateBrand(Long id, Brand brand) {
        Brand existingBrand = brandRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Brand not found with id: " + id));

        // Cập nhật thông tin thương hiệu
        existingBrand.setName(brand.getName());
        existingBrand.setImageUrl(brand.getImageUrl());  // Giả sử có trường logo

        return brandRepository.save(existingBrand);
    }

    // Xóa thương hiệu theo ID
    @Transactional
    public void deleteBrand(Long id) {
        Brand brand = brandRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Brand not found with id: " + id));
        brandRepository.delete(brand);
    }
}

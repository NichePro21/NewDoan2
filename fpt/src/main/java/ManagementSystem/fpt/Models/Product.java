package ManagementSystem.fpt.Models;

import ManagementSystem.fpt.Models.attributes.ProductAttributeValue;
import ManagementSystem.fpt.Util.ProductType;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "tbl_products")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name; // VD: "Áo thun nam màu đỏ size M"

    @Column(nullable = true, unique = true)
    private String sku; // Mã hàng

    @Column(nullable = true, unique = true)
    private String barcode; // Mã vạch

    @Column(nullable = true)
    private Double price;

    @Column(nullable = true)
    private Double capitalPrice;

    @Column(nullable = true)
    private Long stock;

    @Column(nullable = true)
    private Long maxStock;

    @Column(nullable = true)
    private Long minStock;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(columnDefinition = "TEXT")
    private String note;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ProductType type;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "brand_id", nullable = false)
    private Brand brand;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;

    // Nếu là biến thể của một sản phẩm cha
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_id")
    @JsonBackReference
    private Product parent;

    @OneToMany(mappedBy = "parent", cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<Product> variants = new ArrayList<>();

    // Danh sách giá trị thuộc tính (VD: Màu: Đỏ, Size: M)
    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<ProductAttributeValue> attributeValues = new ArrayList<>();

    @Column(name = "image_url", nullable = true)
    private String imageUrl;

    @ElementCollection
    @CollectionTable(name = "product_images", joinColumns = @JoinColumn(name = "product_id"))
    @Column(name = "sub_image_url") // đổi tên cột để không trùng với imageUrl
    private List<String> images = new ArrayList<>(); // ảnh phụ

    @ManyToMany
    @JoinTable(
            name = "product_branches",
            joinColumns = @JoinColumn(name = "product_id"),
            inverseJoinColumns = @JoinColumn(name = "branch_id")
    )
    private List<Branch> branches = new ArrayList<>();


    @ManyToMany
    @JoinTable(
            name = "product_suppliers",
            joinColumns = @JoinColumn(name = "product_id"),
            inverseJoinColumns = @JoinColumn(name = "supplier_id")
    )
    private Set<Supplier> suppliers = new HashSet<>();


    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    public void prePersist() {
        // Lấy thời gian theo múi giờ Việt Nam
        this.createdAt = LocalDateTime.now(java.time.ZoneId.of("Asia/Ho_Chi_Minh"));
    }


}


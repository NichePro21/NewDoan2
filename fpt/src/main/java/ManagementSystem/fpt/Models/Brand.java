package ManagementSystem.fpt.Models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "tbl_brands")
public class Brand {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    @Column(nullable = true)
    private String imageUrl; // Trường lưu trữ URL của hình ảnh thương hiệu

    @OneToMany(mappedBy = "brand")
    @JsonIgnore
    private Set<Product> products = new HashSet<>();
}

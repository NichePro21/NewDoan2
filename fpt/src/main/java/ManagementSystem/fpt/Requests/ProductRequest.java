package ManagementSystem.fpt.Requests;


import ManagementSystem.fpt.Requests.attribute.AttributeRequest;
import ManagementSystem.fpt.Util.ProductType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductRequest {

        @NotBlank(message = "Tên sản phẩm không được để trống")
        private String name;

        @NotNull(message = "Giá bán không được để trống")
        @Positive(message = "Giá bán phải lớn hơn 0")
        private Double price;

        @NotNull(message = "Giá vốn không được để trống")
        @PositiveOrZero(message = "Giá vốn không được âm")
        private Double capitalPrice;

        private String description;

        @NotNull(message = "Loại sản phẩm là bắt buộc")
        private ProductType type;

        @NotNull(message = "Thương hiệu là bắt buộc")
        private Long brandId;

        @NotNull(message = "Danh mục là bắt buộc")
        private Long categoryId;

        private Long maxStock;
        private Long minStock;
        private Long stock;

        private String note;

        // ảnh đại diện (bắt buộc) - lưu path trong DB
        private String imageUrl;

        // ảnh phụ (tùy chọn)
        private List<String> images = new ArrayList<>();

        private List<AttributeRequest> attributes;

        private List<VariantRequest> variants;

        @Data
        @NoArgsConstructor
        @AllArgsConstructor
        public static class VariantRequest {
                private Map<String, String> attributes; // { "Màu": "Đỏ", "Size": "S" }
                private Double price;
                private Double capitalPrice;
                private Long stock;
                private String sku;
                private String barcode;
        }
}

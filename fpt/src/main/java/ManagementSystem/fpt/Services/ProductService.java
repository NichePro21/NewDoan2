package ManagementSystem.fpt.Services;

import ManagementSystem.fpt.Models.Brand;
import ManagementSystem.fpt.Models.Category;
import ManagementSystem.fpt.Models.Product;
import ManagementSystem.fpt.Models.attributes.*;
import ManagementSystem.fpt.Repositories.BrandRepository;
import ManagementSystem.fpt.Repositories.CategoryRepository;
import ManagementSystem.fpt.Repositories.ProductRepository;
import ManagementSystem.fpt.Repositories.Properties.*;
import ManagementSystem.fpt.Requests.ProductRequest;
import ManagementSystem.fpt.Requests.attribute.AttributeDTO;
import ManagementSystem.fpt.Requests.attribute.AttributeRequest;
import ManagementSystem.fpt.Requests.attribute.AttributeValueDTO;
import ManagementSystem.fpt.Requests.attribute.ProductVariantDTO;
import ManagementSystem.fpt.Responses.att.AttributeValueResponse;
import ManagementSystem.fpt.Responses.att.ProductResponseDTO;
import ManagementSystem.fpt.Responses.att.ProductVariantResponse;
import ManagementSystem.fpt.Services.File.FileStorageService;
import ManagementSystem.fpt.Util.NotFoundException;
import ManagementSystem.fpt.Util.mapper.ProductMapper;
import io.jsonwebtoken.io.IOException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductService {

    @Autowired
    private ProductRepository productRepository;
    @Autowired private BrandRepository brandRepository;
    @Autowired private CategoryRepository categoryRepository;
    private final ProductVariantRepository variantRepo;
    private final VariantAttributeValueRepository vavRepo;
    private final AttributeRepository attributeRepo;
    private final AttributeValueRepository attributeValueRepo;
    private final ProductAttributeValueRepository pavRepository;

    @Autowired
    private AttributeValueRepository attributeValueRepository;
    @Autowired
    private ProductVariantRepository productVariantRepository;
    @Autowired
    private AttributeRepository attributeRepository;
    @Autowired
    private FileStorageService fileStorageService;

    //    private final ProductMapper productMapper;
    // Tạo mới sản phẩm
//    public Product createProduct(Product product) {
//        return productRepository.save(product);
//    }
//    public Product createProduct(ProductRequest request) {
//        Product product = new Product();
//
//        // Gán thông tin sản phẩm
//        product.setName(request.getName());
//        product.setPrice(request.getPrice());
//        product.setCapitalPrice(request.getCapitalPrice());
//        product.setDescription(request.getDescription());
//        product.setType(request.getType());
//        product.setMaxStock(request.getMaxStock());
//        product.setMinStock(request.getMinStock());
//        product.setStock(request.getStock());
//        product.setNote(request.getNote());
//
//        // Liên kết brand & category
//        Brand brand = brandRepository.findById(request.getBrandId())
//                .orElseThrow(() -> new RuntimeException("Brand not found with ID = " + request.getBrandId()));
//        product.setBrand(brand);
//
//        Category category = categoryRepository.findById(request.getCategoryId())
//                .orElseThrow(() -> new RuntimeException("Category not found with ID = " + request.getCategoryId()));
//        product.setCategory(category);
//
//        product = productRepository.save(product);
//
//        for (ProductVariantDTO variantDTO : request.getVariants()) {
//            ProductVariant variant = new ProductVariant();
//            variant.setProduct(product);
//            variant.setPrice(variantDTO.getPrice());
//            variant.setCapitalPrice(variantDTO.getCapitalPrice());
//            variant.setStock(variantDTO.getStock());
//
//            variant = variantRepo.save(variant);
//
//            for (AttributeValueDTO attrDTO : variantDTO.getAttributeValues()) {
//                Attribute attr;
//
//                if (attrDTO.getAttributeId() != null) {
//                    attr = attributeRepo.findById(attrDTO.getAttributeId()).orElse(null);
//                    if (attr == null) {
//                        if (attrDTO.getAttributeName() != null && !attrDTO.getAttributeName().isBlank()) {
//                            attr = attributeRepo.findByName(attrDTO.getAttributeName())
//                                    .orElseGet(() -> {
//                                        Attribute newAttr = new Attribute();
//                                        newAttr.setName(attrDTO.getAttributeName());
//                                        return attributeRepo.save(newAttr);
//                                    });
//                        } else {
//                            throw new RuntimeException("Không tìm thấy Attribute với ID = " + attrDTO.getAttributeId()
//                                    + " và cũng không có tên để tạo mới.");
//                        }
//                    }
//                } else if (attrDTO.getAttributeName() != null && !attrDTO.getAttributeName().isBlank()) {
//                    attr = attributeRepo.findByName(attrDTO.getAttributeName())
//                            .orElseGet(() -> {
//                                Attribute newAttr = new Attribute();
//                                newAttr.setName(attrDTO.getAttributeName());
//                                return attributeRepo.save(newAttr);
//                            });
//                } else {
//                    throw new RuntimeException("Thiếu cả attributeId và attributeName.");
//                }
//
//                final Attribute finalAttr = attr; // 🔒 để dùng trong lambda
//
//                AttributeValue attrVal = attributeValueRepo.findByAttributeAndValue(finalAttr, attrDTO.getValue())
//                        .orElseGet(() -> {
//                            AttributeValue newVal = new AttributeValue();
//                            newVal.setAttribute(finalAttr);
//                            newVal.setValue(attrDTO.getValue());
//                            return attributeValueRepo.save(newVal);
//                        });
//
//                VariantAttributeValue vav = new VariantAttributeValue();
//                vav.setVariant(variant);
//                vav.setAttributeValue(attrVal);
//                vavRepo.save(vav);
//            }
//        }
//            return product;
//        }
    @Transactional
    public Product createProduct(ProductRequest request, MultipartFile parentImage, Map<String, MultipartFile> variantImages) throws IOException {
        // 1. Lấy Brand & Category
        Brand brand = brandRepository.findById(request.getBrandId())
                .orElseThrow(() -> new RuntimeException("Brand not found"));
        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));

        // 2. Tạo sản phẩm cha
        Product parent = new Product();
        parent.setName(request.getName());
        parent.setPrice(request.getPrice());
        parent.setCapitalPrice(request.getCapitalPrice());
        parent.setStock(request.getStock());
        parent.setMaxStock(request.getMaxStock());
        parent.setMinStock(request.getMinStock());
        parent.setDescription(request.getDescription());
        parent.setNote(request.getNote());
        parent.setType(request.getType());
        parent.setBrand(brand);
        parent.setCategory(category);
        parent.setSku(generateSku());
        parent.setBarcode(generateBarcode());

        // 2.1 Lưu ảnh sản phẩm cha
        if (parentImage != null && !parentImage.isEmpty()) {
            try {
            String imagePath = fileStorageService.saveFile(parentImage, "products"); // lưu file
            parent.setImageUrl(imagePath); // gán đường dẫn ảnh vào product
            } catch (java.io.IOException e) {
                throw new RuntimeException("Lỗi khi lưu ảnh sản phẩm cha", e);
            }
        } else {
            throw new IllegalArgumentException("Ảnh sản phẩm cha là bắt buộc");
        }
        if (productRepository.existsBySku(parent.getSku())) {
            throw new IllegalArgumentException("SKU đã tồn tại: " + parent.getSku());
        }
        if (productRepository.existsByBarcode(parent.getBarcode())) {
            throw new IllegalArgumentException("Barcode đã tồn tại: " + parent.getBarcode());
        }
        productRepository.save(parent);

        // 3. Xử lý thuộc tính (nếu có)
        List<List<AttributeValue>> attrValueGroups = new ArrayList<>();
        for (AttributeRequest attrReq : request.getAttributes()) {
            Attribute attribute = attributeRepository.findByName(attrReq.getName())
                    .orElseGet(() -> {
                        Attribute newAttr = new Attribute();
                        newAttr.setName(attrReq.getName());
                        return attributeRepository.save(newAttr);
                    });

            List<AttributeValue> values = new ArrayList<>();
            for (String val : attrReq.getValues()) {
                AttributeValue av = attributeValueRepository.findByAttributeAndValue(attribute, val)
                        .orElseGet(() -> {
                            AttributeValue newVal = new AttributeValue();
                            newVal.setAttribute(attribute);
                            newVal.setValue(val);
                            return attributeValueRepository.save(newVal);
                        });
                values.add(av);
            }
            attrValueGroups.add(values);
        }

        // 4. Nếu không có thuộc tính → không tạo biến thể
        if (attrValueGroups.isEmpty()) {
            return parent;
        }

        // 5. Sinh tổ hợp biến thể
        List<List<AttributeValue>> combinations = cartesianProduct(attrValueGroups);

        // 6. Tạo sản phẩm con cho từng tổ hợp
        for (List<AttributeValue> combo : combinations) {
            Product variant = new Product();
            variant.setParent(parent);
            variant.setType(parent.getType());
            variant.setBrand(parent.getBrand());
            variant.setCategory(parent.getCategory());
            variant.setDescription(parent.getDescription());
            variant.setNote(parent.getNote());

            // Tạo tên biến thể
            String variantName = parent.getName();
            Map<String, String> attrMap = new HashMap<>();
            for (AttributeValue av : combo) {
                variantName += " " + av.getAttribute().getName() + " " + av.getValue();
                attrMap.put(av.getAttribute().getName(), av.getValue());
            }
            variant.setName(variantName);

            // Tìm dữ liệu variant trong request nếu có
            Optional<ProductRequest.VariantRequest> variantData = request.getVariants() != null
                    ? request.getVariants().stream()
                    .filter(v -> v.getAttributes().equals(attrMap))
                    .findFirst()
                    : Optional.empty();

            if (variantData.isPresent()) {
                ProductRequest.VariantRequest vreq = variantData.get();
                variant.setPrice(vreq.getPrice() != null ? vreq.getPrice() : parent.getPrice());
                variant.setCapitalPrice(vreq.getCapitalPrice() != null ? vreq.getCapitalPrice() : parent.getCapitalPrice());
                variant.setStock(vreq.getStock() != null ? vreq.getStock() : 0L);
                variant.setSku(vreq.getSku() != null ? vreq.getSku() : generateSku());
                variant.setBarcode(vreq.getBarcode() != null ? vreq.getBarcode() : generateBarcode());
            } else {
                variant.setPrice(parent.getPrice());
                variant.setCapitalPrice(parent.getCapitalPrice());
                variant.setStock(0L);
                variant.setSku(generateSku());
                variant.setBarcode(generateBarcode());
            }

            variant.setMaxStock(parent.getMaxStock());
            variant.setMinStock(parent.getMinStock());

            // Lưu ảnh biến thể nếu có
            String key = String.join("-", attrMap.values()); // ví dụ: "Đỏ-L"
            if (variantImages != null && variantImages.containsKey(key)) {
                MultipartFile file = variantImages.get(key);
                if (file != null && !file.isEmpty()) {
                    try {
                        String imagePath = fileStorageService.saveFile(file, "products");
                        variant.setImageUrl(imagePath);
                    } catch (java.io.IOException e) {
                        throw new RuntimeException("Lỗi khi lưu ảnh cho biến thể: " + key, e);
                    }
                }
            }


            productRepository.save(variant);

            // Lưu quan hệ product - attributeValue
            for (AttributeValue av : combo) {
                ProductAttributeValue pav = new ProductAttributeValue();
                pav.setProduct(variant);
                pav.setAttribute(av.getAttribute());
                pav.setValue(av);
                pavRepository.save(pav);
            }
        }

        return parent;
    }

    @Transactional
    public Product updateProductImages(Product product) {
        // Giả sử productRepository là JpaRepository
        return productRepository.save(product);
    }

    // Hàm sinh mã SKU
    private String generateSku() {
        return "SKU-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }

    // Hàm sinh barcode
    private String generateBarcode() {
        return String.valueOf(System.currentTimeMillis()).substring(5);
    }

    // Cartesian Product
    private List<List<AttributeValue>> cartesianProduct(List<List<AttributeValue>> lists) {
        List<List<AttributeValue>> resultLists = new ArrayList<>();
        if (lists.isEmpty()) {
            resultLists.add(new ArrayList<>());
            return resultLists;
        } else {
            List<AttributeValue> firstList = lists.get(0);
            List<List<AttributeValue>> remainingLists = cartesianProduct(lists.subList(1, lists.size()));
            for (AttributeValue condition : firstList) {
                for (List<AttributeValue> remainingList : remainingLists) {
                    List<AttributeValue> resultList = new ArrayList<>();
                    resultList.add(condition);
                    resultList.addAll(remainingList);
                    resultLists.add(resultList);
                }
            }
        }
        return resultLists;
    }
    // Lấy tất cả sản phẩm
    public List<Product> getAllProduct() {
        List<Product> allProducts = productRepository.findAll();

        // Lọc lấy các sản phẩm cha (có variants không rỗng)
        List<Product> parents = allProducts.stream()
                .filter(p -> p.getVariants() != null && !p.getVariants().isEmpty())
                .collect(Collectors.toList());

        return parents;
    }

//    public List<ProductResponseDTO> getAllProducts() {
//        List<Product> products = productRepository.findAll();
//
//        return products.stream().map(product -> {
//            ProductResponseDTO dto = new ProductResponseDTO();
//            dto.setId(product.getId());
//            dto.setName(product.getName());
//            dto.setPrice(product.getPrice());
//            dto.setCapitalPrice(product.getCapitalPrice());
//            dto.setStock(product.getStock());
//            dto.setMaxStock(product.getMaxStock());
//            dto.setMinStock(product.getMinStock());
//            dto.setDescription(product.getDescription());
//            dto.setNote(product.getNote());
//            dto.setType(product.getType()); // nếu bạn dùng enum
//
//            dto.setBrand(product.getBrand());             // nếu bạn muốn trả full brand
//            dto.setCategory(product.getCategory());       // nếu bạn muốn trả full category
//            List<ProductVariantResponse> variantDTOs = product.getVariants().stream().map(variant -> {
//                ProductVariantResponse variantDTO = new ProductVariantResponse();
//                variantDTO.setId(variant.getId());
//                variantDTO.setPrice(variant.getPrice());
//                variantDTO.setStock(variant.getStock());
//
//                List<AttributeValueResponse> attrValues = variant.getAttributeValues().stream().map(vav -> {
//                    AttributeValue val = vav.getAttributeValue();
//                    AttributeValueResponse avr = new AttributeValueResponse();
//                    avr.setId(val.getId());
//                    avr.setValue(val.getValue());
//                    avr.setAttributeName(val.getAttribute().getName());
//                    return avr;
//                }).toList();
//
//                variantDTO.setAttributeValues(attrValues);
//                return variantDTO;
//            }).toList();
//
//            dto.setVariants(variantDTOs);
//            return dto;
//        }).toList();
//    }

    // Lấy sản phẩm theo ID
//    public ProductResponseDTO getProductById(Long id) {
//        Product product = productRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Product not found"));
//
//        return productMapper.toResponseDTO(product);
//    }


    // Cập nhật sản phẩm theo ID
//    @Transactional
//    public Product updateProduct(Long id, ProductRequest request) {
//        Product existingProduct = productRepository.findById(id)
//                .orElseThrow(() -> new IllegalArgumentException("Product not found with id: " + id));
//
//        // Cập nhật thông tin cơ bản
//        existingProduct.setName(request.getName());
//        existingProduct.setPrice(request.getPrice());
//        existingProduct.setCapitalPrice(request.getCapitalPrice());
//        existingProduct.setStock(request.getStock());
//        existingProduct.setMaxStock(request.getMaxStock());
//        existingProduct.setMinStock(request.getMinStock());
//        existingProduct.setDescription(request.getDescription());
//        existingProduct.setNote(request.getNote());
//        existingProduct.setType(request.getType());
//
//        // Cập nhật brand và category
//        Brand brand = brandRepository.findById(request.getBrandId())
//                .orElseThrow(() -> new IllegalArgumentException("Brand not found with id: " + request.getBrandId()));
//        Category category = categoryRepository.findById(request.getCategoryId())
//                .orElseThrow(() -> new IllegalArgumentException("Category not found with id: " + request.getCategoryId()));
//        existingProduct.setBrand(brand);
//        existingProduct.setCategory(category);
//
//        // Xóa variant cũ (nếu cần)
//        productVariantRepository.deleteByProduct(existingProduct);
//
//        // Tạo variants mới
//        List<ProductVariant> variants = new ArrayList<>();
//        for (ProductVariantDTO variantDTO : request.getVariants()) {
//            ProductVariant variant = new ProductVariant();
//            variant.setPrice(variantDTO.getPrice());
//            variant.setCapitalPrice(variantDTO.getCapitalPrice());
//            variant.setStock(variantDTO.getStock());
//            variant.setProduct(existingProduct);
//
//            List<VariantAttributeValue> attrValues = new ArrayList<>();
//            for (AttributeValueDTO avDTO : variantDTO.getAttributeValues()) {
//                Attribute attribute = attributeRepository.findByName(avDTO.getAttributeName())
//                        .orElseGet(() -> {
//                            Attribute newAttr = new Attribute();
//                            newAttr.setName(avDTO.getAttributeName());
//                            return attributeRepository.save(newAttr);
//                        });
//
//                AttributeValue value = attributeValueRepository.findByValueAndAttribute(avDTO.getValue(), attribute)
//                        .orElseGet(() -> {
//                            AttributeValue newValue = new AttributeValue();
//                            newValue.setValue(avDTO.getValue());
//                            newValue.setAttribute(attribute);
//                            return attributeValueRepository.save(newValue);
//                        });
//
//                VariantAttributeValue vav = new VariantAttributeValue();
//                vav.setAttributeValue(value);
//                vav.setVariant(variant);
//                attrValues.add(vav);
//            }
//
//            variant.setAttributeValues(attrValues);
//            variants.add(variant);
//        }
//
//        existingProduct.setVariants(variants);
//
//        return productRepository.save(existingProduct);
//    }



    // Xóa sản phẩm theo ID
    @Transactional
    public void deleteProduct(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
        productRepository.delete(product);
    }

}
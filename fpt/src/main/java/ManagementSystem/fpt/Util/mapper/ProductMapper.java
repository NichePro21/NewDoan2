package ManagementSystem.fpt.Util.mapper;

import ManagementSystem.fpt.Models.Product;
import ManagementSystem.fpt.Models.attributes.Attribute;
import ManagementSystem.fpt.Models.attributes.AttributeValue;
import ManagementSystem.fpt.Models.attributes.ProductVariant;
import ManagementSystem.fpt.Models.attributes.VariantAttributeValue;
import ManagementSystem.fpt.Requests.attribute.AttributeDTO;
import ManagementSystem.fpt.Requests.attribute.AttributeValueDTO;
import ManagementSystem.fpt.Responses.att.AttributeValueResponse;
import ManagementSystem.fpt.Responses.att.ProductResponseDTO;
import ManagementSystem.fpt.Responses.att.ProductVariantResponse;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class ProductMapper {

//    public ProductResponseDTO toResponseDTO(Product product) {
//        ProductResponseDTO dto = new ProductResponseDTO();
//        dto.setId(product.getId());
//        dto.setName(product.getName());
//        dto.setPrice(product.getPrice());
//        dto.setCapitalPrice(product.getCapitalPrice());
//        dto.setStock(product.getStock());
//        dto.setMinStock(product.getMinStock());
//        dto.setMaxStock(product.getMaxStock());
//        dto.setDescription(product.getDescription());
//        dto.setNote(product.getNote());
//        dto.setType(product.getType());
//        dto.setBrand(product.getBrand());
//        dto.setCategory(product.getCategory());
//
//        List<ProductVariantResponse> variantResponses = product.getVariants().stream()
//                .map(this::toVariantResponse)
//                .collect(Collectors.toList());
//        dto.setVariants(variantResponses);
//
//        return dto;
//    }

    public ProductVariantResponse toVariantResponse(ProductVariant variant) {
        ProductVariantResponse response = new ProductVariantResponse();
        response.setId(variant.getId());
        response.setPrice(variant.getPrice());
        response.setCapitalPrice(variant.getCapitalPrice());
        response.setStock(variant.getStock());

        List<AttributeValueResponse> attributeValues = variant.getAttributeValues().stream()
                .map(this::toAttributeValueResponse)
                .collect(Collectors.toList());
        response.setAttributeValues(attributeValues);

        return response;
    }


    public AttributeValueResponse toAttributeValueResponse(VariantAttributeValue vav) {
        AttributeValue value = vav.getAttributeValue();
        Attribute attribute = value.getAttribute();

        AttributeValueResponse dto = new AttributeValueResponse();
        dto.setId(value.getId());
        dto.setValue(value.getValue());

        if (attribute != null) {
            dto.setId(attribute.getId());
            dto.setAttributeName(attribute.getName());
        }

        return dto;
    }

}
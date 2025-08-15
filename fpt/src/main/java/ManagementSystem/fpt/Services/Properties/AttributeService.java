package ManagementSystem.fpt.Services.Properties;

import ManagementSystem.fpt.Models.attributes.Attribute;
import ManagementSystem.fpt.Repositories.Properties.AttributeRepository;
import ManagementSystem.fpt.Requests.attribute.AttributeDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AttributeService {

    @Autowired
    private AttributeRepository attributeRepository;

    public List<AttributeDTO> getAllAttributes() {
        return attributeRepository.findAll().stream().map(attr -> {
            AttributeDTO dto = new AttributeDTO();
            dto.setId(attr.getId());
            dto.setName(attr.getName());
            return dto;
        }).collect(Collectors.toList());
    }

    public AttributeDTO createAttribute(AttributeDTO dto) {
        if (attributeRepository.existsByName(dto.getName())) {
            throw new IllegalArgumentException("Tên thuộc tính đã tồn tại.");
        }

        Attribute attr = new Attribute();
        attr.setName(dto.getName());
        attr = attributeRepository.save(attr);

        dto.setId(attr.getId());
        return dto;
    }

    public AttributeDTO updateAttribute(Long id, AttributeDTO dto) {
        Attribute attr = attributeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy thuộc tính"));

        attr.setName(dto.getName());
        attr = attributeRepository.save(attr);

        dto.setId(attr.getId());
        return dto;
    }

    public void deleteAttribute(Long id) {
        if (!attributeRepository.existsById(id)) {
            throw new RuntimeException("Không tìm thấy thuộc tính");
        }
        attributeRepository.deleteById(id);
    }
}
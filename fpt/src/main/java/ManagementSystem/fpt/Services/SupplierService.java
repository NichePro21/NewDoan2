package ManagementSystem.fpt.Services;

import ManagementSystem.fpt.Models.Supplier;
import ManagementSystem.fpt.Repositories.SupplierRepository;
import ManagementSystem.fpt.Requests.SupplierRequest;
import ManagementSystem.fpt.Responses.supplier.SupplierResponse;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class SupplierService {

    @Autowired
    private SupplierRepository supplierRepository;

    public List<Supplier> getAllSuppliers() {
        return supplierRepository.findAll();
    }

    public Optional<Supplier> getSupplierById(Long id) {
        return supplierRepository.findById(id);
    }

    public Supplier createSupplier(Supplier Supplier) {
        if (supplierRepository.existsByPhone(Supplier.getPhone())) {
            throw new IllegalArgumentException("Phone number already registered");
        }
        Supplier.setCreatedDate(new Date());
        return supplierRepository.save(Supplier);
    }

    public SupplierResponse updateSupplier(Long id, SupplierRequest request) {
        Supplier supplier = supplierRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Nhà cung cấp không tồn tại"));

        // Kiểm tra trùng phone (loại trừ supplier hiện tại)
        if (!supplier.getPhone().equals(request.getPhone())) {
            boolean existsPhone = supplierRepository.existsByPhoneAndIdNot(request.getPhone(), id);
            if (existsPhone) {
                throw new RuntimeException("Số điện thoại đã tồn tại!");
            }
            supplier.setPhone(request.getPhone());
        }

        // Kiểm tra trùng email (loại trừ supplier hiện tại)
        if (!supplier.getEmail().equals(request.getEmail())) {
            boolean existsEmail = supplierRepository.existsByEmailAndIdNot(request.getEmail(), id);
            if (existsEmail) {
                throw new RuntimeException("Email đã tồn tại!");
            }
            supplier.setEmail(request.getEmail());
        }

        supplier.setName(request.getName());
        supplier.setAddress(request.getAddress());
        supplier.setRegion(request.getRegion());
        supplier.setWard(request.getWard());
        supplier.setCompany(request.getCompany());
        supplier.setTaxCode(request.getTaxCode());
        supplier.setSupplierGroup(request.getSupplierGroup());
        supplier.setNote(request.getNote());

        Supplier updated = supplierRepository.save(supplier);

        return new SupplierResponse(
                updated.getId(),
                updated.getName(),
                updated.getPhone(),
                updated.getEmail(),
                updated.getAddress(),
                updated.getRegion(),
                updated.getWard(),
                updated.getCompany(),
                updated.getTaxCode(),
                updated.getSupplierGroup(),
                updated.getNote(),
                updated.getCreatedBy(),
                updated.getCreatedDate()
        );
    }


    public void deleteSupplier(Long id) {
        supplierRepository.deleteById(id);
    }
}

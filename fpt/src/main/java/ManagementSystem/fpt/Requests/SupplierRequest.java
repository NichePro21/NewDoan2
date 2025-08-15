package ManagementSystem.fpt.Requests;

import ManagementSystem.fpt.Models.Supplier;
import lombok.*;

@Data
public class SupplierRequest {
    private String name;
    private String phone;
    private String email;
    private String address;
    private String region;
    private String ward;
    private String company;
    private String taxCode;
    private Supplier.SupplierGroup supplierGroup; // Enum
    private String note;
    private String createdBy; // Nếu muốn cập nhật cả người tạo
}


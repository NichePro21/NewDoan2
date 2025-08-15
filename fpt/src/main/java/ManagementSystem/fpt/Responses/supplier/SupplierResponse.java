package ManagementSystem.fpt.Responses.supplier;

import ManagementSystem.fpt.Models.Supplier;
import lombok.*;

import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class SupplierResponse {
    private Long id;
    private String name;
    private String phone;
    private String email;
    private String address;
    private String region;
    private String ward;
    private String company;
    private String taxCode;
    private Supplier.SupplierGroup supplierGroup;
    private String note;
    private String createdBy;
    private Date createdDate;
}


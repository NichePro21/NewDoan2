package ManagementSystem.fpt.Models;
import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

@Entity
@Table(name = "suppliers")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Supplier {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String phone;

    @Column(unique = true, nullable = false)
    private String email;

    @Column
    private String address;

    @Column
    private String region;

    @Column
    private String ward;

    @Column
    private String company;

    @Column(name = "tax_code")
    private String taxCode;

    public enum SupplierGroup {
        Domestic, International
    }

    @Enumerated(EnumType.STRING)
    @Column(name = "supplier_group")
    private SupplierGroup supplierGroup;

    @Column
    private String note;

    @Column(name = "created_by")
    private String createdBy;

    @Column(name = "created_date", updatable = false)
    @Temporal(TemporalType.TIMESTAMP)
    private Date createdDate;
}

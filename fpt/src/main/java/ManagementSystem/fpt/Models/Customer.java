package ManagementSystem.fpt.Models;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.Date;

@Entity
@Table(name = "customers")
@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String phone;

    @Column
    private String address;

    @Column
    private String city;

    @Column
    private String ward;

    @Column
    private LocalDate birthdate;

    @Enumerated(EnumType.STRING)
    @Column
    private Gender gender;

    @Enumerated(EnumType.STRING)
    @Column(name = "customer_type")
    private CustomerType customerType;

    @Column(name = "tax_code")
    private String taxCode;

    @Column(unique = true)
    private String email;

    @Column
    private String facebook;

    @Enumerated(EnumType.STRING)
    @Column(name = "customer_group")
    private CustomerGroup customerGroup;

    @Column(name = "created_by", nullable = false)
    private String createdBy;

    @Column(name = "created_date", nullable = false, updatable = false)
    @Temporal(TemporalType.TIMESTAMP)
    private Date createdDate;

    @Column
    private String note;

    @Column(name = "image_url")
    private String imageUrl;

    public enum Gender {
        Male, Female
    }

    public enum CustomerType {
        Person, Company
    }

    public enum CustomerGroup {
        RetailCustomer, BulkBuyer
    }
}


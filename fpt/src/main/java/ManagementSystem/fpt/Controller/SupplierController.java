package ManagementSystem.fpt.Controller;

import ManagementSystem.fpt.Models.Supplier;
import ManagementSystem.fpt.Requests.SupplierRequest;
import ManagementSystem.fpt.Responses.ApiResponse;
import ManagementSystem.fpt.Responses.supplier.SupplierResponse;
import ManagementSystem.fpt.Services.SupplierService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/suppliers")
public class SupplierController {

    @Autowired
    private SupplierService supplierService;

    @Autowired
    private ApiResponse apiResponse;

    @GetMapping
    public ResponseEntity<?> getAllSuppliers() {
        try {
            List<Supplier> Suppliers = supplierService.getAllSuppliers();
            return apiResponse.ok("Fetched all Suppliers successfully", Suppliers);
        } catch (Exception e) {
            return apiResponse.failure(e.getMessage(), null, HttpStatus.INTERNAL_SERVER_ERROR.value());
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getSupplierById(@PathVariable Long id) {
        try {
            Supplier Supplier = supplierService.getSupplierById(id)
                    .orElseThrow(() -> new RuntimeException("Supplier not found"));
            return apiResponse.ok("Fetched Supplier successfully", Supplier);
        } catch (RuntimeException e) {
            return apiResponse.failure(e.getMessage(), null, HttpStatus.NOT_FOUND.value());
        } catch (Exception e) {
            return apiResponse.failure(e.getMessage(), null, HttpStatus.INTERNAL_SERVER_ERROR.value());
        }
    }


    @PostMapping
    public ResponseEntity<?> createSupplier(@Valid @RequestBody Supplier Supplier, BindingResult rs) {
        try {
            if (rs.hasErrors()) {
                return apiResponse.failure("Invalid", rs.getAllErrors(), HttpStatus.UNPROCESSABLE_ENTITY.value());
            } else {
                Supplier createdSupplier = supplierService.createSupplier(Supplier);
                return apiResponse.ok("Created customer success", createdSupplier);
            }
        } catch (Exception e) {
            return apiResponse.failure(e.getMessage(), null, HttpStatus.INTERNAL_SERVER_ERROR.value());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateSupplier(
            @PathVariable Long id,
            @Valid @RequestBody SupplierRequest supplierRequest,
            BindingResult rs) {

        if (rs.hasErrors()) {
            return apiResponse.failure(
                    "Invalid data",
                    rs.getAllErrors(),
                    HttpStatus.UNPROCESSABLE_ENTITY.value()
            );
        }

        SupplierResponse updatedSupplier = supplierService.updateSupplier(id, supplierRequest);
        return apiResponse.ok("Updated Supplier successfully", updatedSupplier);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteSupplier(@PathVariable Long id) {
        supplierService.deleteSupplier(id);
        return apiResponse.ok("Deleted Supplier successfully", null);
    }
}

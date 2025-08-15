package ManagementSystem.fpt.Repositories;

import ManagementSystem.fpt.Models.Address;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import java.util.List;

@EnableJpaRepositories
public interface AddressRepository extends JpaRepository<Address, Long> {

    List<Address> findByEmployeeId(Long id);
}

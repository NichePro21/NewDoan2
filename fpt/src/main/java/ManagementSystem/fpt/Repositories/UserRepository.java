package ManagementSystem.fpt.Repositories;

import ManagementSystem.fpt.Models.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<Employee, Long> {


    Optional<Employee> findByEmail(String email);

    Optional<Employee> findByUsernameOrEmail(String username, String email);

    Optional<Employee> findByUsername(String username);

    Boolean existsByUsername(String username);

    Boolean existsByEmail(String email);

    @Modifying
    @Query("UPDATE Employee u SET u.isVerified = TRUE, u.verificationCode = NULL WHERE u.email = :email AND u.verificationCode = :verificationCode")
    int verifyUserByEmail(@Param("email") String email, @Param("verificationCode") String verificationCode);


    @Modifying
    @Query("UPDATE Employee u SET u.verificationCode = :verificationCode WHERE u.email = :email")
    int updateVerificationCodeByEmail(@Param("verificationCode") String verificationCode, @Param("email") String email);
}





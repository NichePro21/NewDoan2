package ManagementSystem.fpt;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@EntityScan("ManagementSystem.fpt.Models")
@EnableJpaRepositories("ManagementSystem.fpt.Repositories")
@SpringBootApplication
public class FptApplication {

	public static void main(String[] args) {
		SpringApplication.run(FptApplication.class, args);
	}

}

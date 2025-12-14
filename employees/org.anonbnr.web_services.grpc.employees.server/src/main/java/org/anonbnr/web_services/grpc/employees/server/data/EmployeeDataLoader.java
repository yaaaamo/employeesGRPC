package org.anonbnr.web_services.grpc.employees.server.data;

import org.anonbnr.web_services.grpc.employees.server.model.Employee;
import org.anonbnr.web_services.grpc.employees.server.repository.EmployeeRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class EmployeeDataLoader {
	
	// Logger instance for logging information
		private Logger logger = LoggerFactory.getLogger(EmployeeDataLoader.class);
	
	@Bean
	CommandLineRunner preloadDatabase(EmployeeRepository repository) {
		return args -> {
			logger.info("Preloading database with " + repository.save(
					new Employee("John Doe", "Developer", "john.doe@example.com")));
			logger.info("Preloading database with " + repository.save(
					new Employee("Jane Smith", "Manager", "jane.smith@example.com")));
        };
	}
}

package es.franvillalbaweb.tu_cv_spring_boot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

@SpringBootApplication
// Para despliegue en tomcat externo hereda de SpringBootServletInitializer
public class TuCvSpringBootApplication extends SpringBootServletInitializer {

	public static void main(String[] args) {
		SpringApplication.run(TuCvSpringBootApplication.class, args);
	}

}

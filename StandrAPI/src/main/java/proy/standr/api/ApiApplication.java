package proy.standr.api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * La clase de arranque de la API.
 * @author alex
 */
@SpringBootApplication
public class ApiApplication {
	
	/**
	 * Método main. Arranque... de nuevo
	 * @param args
	 */
	public static void main(String[] args) {
		SpringApplication.run(ApiApplication.class, args);
	}

}

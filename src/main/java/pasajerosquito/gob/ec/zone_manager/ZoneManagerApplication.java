package pasajerosquito.gob.ec.zone_manager;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;

@SpringBootApplication
@EntityScan(basePackages = "pasajerosquito.gob.ec.zone_manager.entities")
public class ZoneManagerApplication {
	public static void main(String[] args) {
		SpringApplication.run(ZoneManagerApplication.class, args);
	}
}
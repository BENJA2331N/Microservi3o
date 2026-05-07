package MIcroservicioB.MicroservicioVentas;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class MicroservicioVentasApplication {

    public static void main(String[] args) {
        SpringApplication.run(MicroservicioVentasApplication.class, args);
    }

    @Bean
    public CommandLineRunner printSwaggerUrl() {
        return args -> {
            System.out.println("\n----------------------------------------------------------");
            System.out.println("Microservicio Ventas ejecutándose con éxito!");
            System.out.println("Accede a Swagger UI en: http://localhost:8082/swagger-ui/index.html");
            System.out.println("----------------------------------------------------------\n");
        };
    }
}
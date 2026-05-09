package MIcroservicioB.BffOrquestador.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
public class BffController {

    @Autowired
    private WebClient.Builder webClientBuilder;

    @GetMapping
    public Mono<Map<String, Object>> getDashboardData() {
        // Llamada a Microservicio A (Productos) en el puerto 9090
        Mono<Object> productos = webClientBuilder.build()
                .get()
                .uri("http://localhost:9090/api/products")
                .retrieve()
                .bodyToMono(Object.class);

        // Llamada a Microservicio B (Ventas) en el puerto 8082
        Mono<Object> ventas = webClientBuilder.build()
                .get()
                .uri("http://localhost:8082/api/ventas")
                .retrieve()
                .bodyToMono(Object.class);

        // Combinamos la respuesta en un solo JSON "Pro" para el frontend
        return Mono.zip(productos, ventas).map(tuple -> {
            Map<String, Object> response = new HashMap<>();
            response.put("listaProductos", tuple.getT1());
            response.put("listaVentas", tuple.getT2());
            response.put("mensaje", "Datos unificados por el BFF");
            return response;
        });
    }
}
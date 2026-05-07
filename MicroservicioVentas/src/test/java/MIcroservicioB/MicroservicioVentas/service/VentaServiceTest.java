package MIcroservicioB.MicroservicioVentas.service;

import MIcroservicioB.MicroservicioVentas.model.VentaModel;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

@SpringBootTest
class VentaServiceTest {

    @Autowired
    private VentaService ventaService;

    @Test
    void testListarVentasNoNulo() {
        // Ejecución: Llamamos al método del servicio
        List<VentaModel> ventas = ventaService.listarVentas();

        // Verificación: Aseguramos que la lista no sea nula
        assertNotNull(ventas);
        System.out.println("LOG TEST: Verificación de lista de ventas completada con éxito.");
    }
}
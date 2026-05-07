package MIcroservicioB.MicroservicioVentas.controller;


import MIcroservicioB.MicroservicioVentas.model.VentaModel;
import MIcroservicioB.MicroservicioVentas.service.VentaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ventas")
public class VentaController {
    @Autowired
    private VentaService ventaService;

    @GetMapping
    public List<VentaModel> obtenerTodas() {
        return ventaService.listarVentas();
    }

    @PostMapping
    public VentaModel crearVenta(@RequestBody VentaModel venta) {
        return ventaService.registrarVenta(venta);
    }
}
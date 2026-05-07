package MIcroservicioB.MicroservicioVentas.service;

import MIcroservicioB.MicroservicioVentas.model.VentaModel;
import MIcroservicioB.MicroservicioVentas.repository.VentaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class VentaService {
    @Autowired
    private VentaRepository ventaRepository;

    public List<VentaModel> listarVentas() {
        System.out.println("LOG: Consultando historial de ventas.");
        return ventaRepository.findAll();
    }

    public VentaModel registrarVenta(VentaModel venta) {
        System.out.println("LOG: Registrando venta para el cliente: " + venta.getCliente());
        return ventaRepository.save(venta);
    }
}
package MIcroservicioB.MicroservicioVentas.repository;

import MIcroservicioB.MicroservicioVentas.model.VentaModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VentaRepository extends JpaRepository<VentaModel, Long> {
    // Aquí ya no necesitas escribir nada más, JpaRepository hace el trabajo
}
package MIcroservicioB.MicroservicioVentas.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "ventas")
@Data
public class VentaModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long productoId;
    private Integer cantidad;
    private String cliente;
    private Double total;
    private LocalDateTime fechaVenta;


    protected void onCreate() { fechaVenta = LocalDateTime.now(); }
}
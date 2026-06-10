package ni.edu.uam.Facturacion.model;

import lombok.Getter;
import lombok.Setter;
import org.openxava.annotations.DefaultValueCalculator;
import org.openxava.calculators.CurrentLocalDateCalculator;
import org.openxava.model.Identifiable;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.ws.rs.DefaultValue;
import java.time.LocalDate;

@Entity
@Table(name= "factura")
@Getter
@Setter
public class Factura extends Identifiable {
    
    private LocalDate fecha;
    private String numeroFactura;
    @DefaultValueCalculator(CurrentLocalDateCalculator.class)
    @ManyToOne
    @JoinColumn(name = "cliente_id")
    private Cliente cliente;
}

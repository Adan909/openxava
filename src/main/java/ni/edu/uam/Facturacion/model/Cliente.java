package ni.edu.uam.Facturacion.model;

import lombok.Getter;
import lombok.Setter;
import java.util.Collection;

import org.openxava.annotations.ListProperties;
import org.openxava.model.Identifiable;

import javax.persistence.*;
import java.util.Collection;


@Entity
@Table(name = "cliente")
@Getter
@Setter
public class Cliente extends Identifiable {

    private String nombre;
    private String apellido;
    @ElementCollection
    @ListProperties("direccion,indicaciones,departamento.nombre,municipio.nombre")
    private Collection<Direccion> direcciones;
    private String telefono;



}

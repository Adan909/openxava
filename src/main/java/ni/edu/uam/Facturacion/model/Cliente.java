package ni.edu.uam.Facturacion.model;

import lombok.Getter;
import lombok.Setter;

import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.Id;


@Entity
@Table(name = "cliente")
@Getter
@Setter
public class Cliente extends BaseEntity {

    private String nombre;
    private String apellido;
    private String direccion;
    private String telefono;



}

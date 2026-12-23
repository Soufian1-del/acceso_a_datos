package es.fplumara.dam.ad.p20.modelo;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;
/**
 * Moto que un cliente deja en el Garaje Rueda Libre para repararla.
 * Es una entidad: Hibernate guarda cada objeto Moto como una fila de la tabla motos.
 */
@Entity
@Table(name = "motos")
public class Moto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String matricula;
    private String marca;
    private String modelo;
    private int cilindrada;
    private String propietario;
    private LocalDate fechaEntrada;
    private double presupuesto;
    // JPA necesita un constructor sin parámetros para crear los objetos al leer de la BD
    public Moto() {
    }
    public Moto(String matricula, String marca, String modelo, int cilindrada,
                String propietario, LocalDate fechaEntrada, double presupuesto) {
        this.matricula = matricula;
        this.marca = marca;
        this.modelo = modelo;
        this.cilindrada = cilindrada;
        this.propietario = propietario;
        this.fechaEntrada = fechaEntrada;
        this.presupuesto = presupuesto;
    }
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getMatricula() {
        return matricula;
    }
    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }
    public String getMarca() {
        return marca;
    }
    public void setMarca(String marca) {
        this.marca = marca;
    }
    public String getModelo() {
        return modelo;
    }
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    public int getCilindrada() {
        return cilindrada;
    }
    public void setCilindrada(int cilindrada) {
        this.cilindrada = cilindrada;
    }
    public String getPropietario() {
        return propietario;
    }
    public void setPropietario(String propietario) {
        this.propietario = propietario;
    }
    public LocalDate getFechaEntrada() {
        return fechaEntrada;
    }
    public void setFechaEntrada(LocalDate fechaEntrada) {
        this.fechaEntrada = fechaEntrada;
    }
    public double getPresupuesto() {
        return presupuesto;
    }
    public void setPresupuesto(double presupuesto) {
        this.presupuesto = presupuesto;
    }
    @Override
    public String toString() {
        return id + " | " + matricula + " | " + marca + " " + modelo + " | " +
                cilindrada + " cc | "
                + propietario + " | " + fechaEntrada + " | " + presupuesto + " €";
    }
}
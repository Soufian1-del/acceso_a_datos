package es.fplumara.dam.ad.p22.modelo;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;
/**
 * Entidad JPA: cada objeto Tarea corresponde a una fila de la tabla tareas.
 */
@Entity
@Table(name = "tareas")
public class Tarea {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titulo;
    private String asignatura;
    @Column(name = "fecha_entrega")
    private LocalDate fechaEntrega;
    @Column(name = "horas_estimadas")
    private int horasEstimadas;
    private boolean completada;
    // Constructor vacío: Hibernate lo necesita para crear objetos al leer filas
    public Tarea() {
    }
    // Constructor sin id: el id lo genera la base de datos
    public Tarea(String titulo, String asignatura, LocalDate fechaEntrega, int
            horasEstimadas, boolean completada) {
        this.titulo = titulo;
        this.asignatura = asignatura;
        this.fechaEntrega = fechaEntrega;
        this.horasEstimadas = horasEstimadas;
        this.completada = completada;
    }
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getTitulo() {
        return titulo;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    public String getAsignatura() {
        return asignatura;
    }
    public void setAsignatura(String asignatura) {
        this.asignatura = asignatura;
    }
    public LocalDate getFechaEntrega() {
        return fechaEntrega;
    }
    public void setFechaEntrega(LocalDate fechaEntrega) {
        this.fechaEntrega = fechaEntrega;
    }
    public int getHorasEstimadas() {
        return horasEstimadas;
    }
    public void setHorasEstimadas(int horasEstimadas) {
        this.horasEstimadas = horasEstimadas;
    }
    public boolean isCompletada() {
        return completada;
    }
    public void setCompletada(boolean completada) {
        this.completada = completada;
    }
    @Override
    public String toString() {
        String estado;
        if (completada) {
            estado = "completada";
        } else {
            estado = "pendiente";
        }
        return "Tarea " + id + ": " + titulo + " (" + asignatura + "), entrega " +
                fechaEntrega
                + ", " + horasEstimadas + " h, " + estado;
    }
}
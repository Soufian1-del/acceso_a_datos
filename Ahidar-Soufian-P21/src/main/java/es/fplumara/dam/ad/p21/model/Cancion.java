package es.fplumara.dam.ad.p21.model;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "cancion")
public class Cancion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 80)
    private String titulo;
    private int pista;
    // Duración en segundos
    private int duracion;
    // Paso 8: carga perezosa (LAZY)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "album_id")
    private Album album;
    // Paso 5
    @ManyToMany
    @JoinTable(name = "cancion_colaborador",
            joinColumns = @JoinColumn(name = "cancion_id"),
            inverseJoinColumns = @JoinColumn(name = "artista_id"))
    @OrderBy("nombre")
    private List<Artista> colaboradores = new ArrayList<>();
    public Cancion() {
    }
    public Cancion(String titulo, int pista, int duracion) {
        this.titulo = titulo;
        this.pista = pista;
        this.duracion = duracion;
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
    public int getPista() {
        return pista;
    }
    public void setPista(int pista) {
        this.pista = pista;
    }
    public int getDuracion() {
        return duracion;
    }
    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }
    public Album getAlbum() {
        return album;
    }
    public void setAlbum(Album album) {
        this.album = album;
    }
    // Paso 5
    public List<Artista> getColaboradores() {
        return colaboradores;
    }
    public void setColaboradores(List<Artista> colaboradores) {
        this.colaboradores = colaboradores;
    }
    // Devuelve la duración con el formato minutos:segundos (por ejemplo, 3:05)
    public String getDuracionTexto() {
        int minutos = duracion / 60;
        int segundos = duracion % 60;
        return String.format("%d:%02d", minutos, segundos);
    }
    @Override
    public String toString() {
        return pista + ". " + titulo + " - " + getDuracionTexto();
    }
}
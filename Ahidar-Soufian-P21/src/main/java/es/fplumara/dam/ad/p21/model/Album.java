package es.fplumara.dam.ad.p21.model;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "album")
public class Album {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 80)
    private String titulo;
    private int anio;
    @ManyToOne
    @JoinColumn(name = "artista_id")
    private Artista artista;
    // Paso 11: cascada
    @OneToMany(mappedBy = "album", cascade = CascadeType.ALL)
    @OrderBy("pista")
    private List<Cancion> canciones = new ArrayList<>();
    public Album() {
    }
    public Album(String titulo, int anio) {
        this.titulo = titulo;
        this.anio = anio;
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
    public int getAnio() {
        return anio;
    }
    public void setAnio(int anio) {
        this.anio = anio;
    }
    public Artista getArtista() {
        return artista;
    }
    public void setArtista(Artista artista) {
        this.artista = artista;
    }
    // Paso 4
    public List<Cancion> getCanciones() {
        return canciones;
    }
    public void setCanciones(List<Cancion> canciones) {
        this.canciones = canciones;
    }
    // Paso 11
    public void anadirCancion(Cancion cancion) {
        canciones.add(cancion);
        cancion.setAlbum(this);
    }
    @Override
    public String toString() {
        return titulo + " (" + anio + ")";
    }
}
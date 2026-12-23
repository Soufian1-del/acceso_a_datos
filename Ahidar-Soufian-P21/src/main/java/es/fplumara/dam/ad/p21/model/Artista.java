package es.fplumara.dam.ad.p21.model;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "artista")
public class Artista {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 80)
    private String nombre;
    @Column(length = 40)
    private String pais;
    // Paso 11: cascada
    @OneToMany(mappedBy = "artista", cascade = CascadeType.ALL)
    @OrderBy("anio")
    private List<Album> albumes = new ArrayList<>();

    public Artista() {
    }
    public Artista(String nombre, String pais) {
        this.nombre = nombre;
        this.pais = pais;
    }
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getPais() {
        return pais;
    }
    public void setPais(String pais) {
        this.pais = pais;
    }
    // Paso 4
    public List<Album> getAlbumes() {
        return albumes;
    }
    public void setAlbumes(List<Album> albumes) {
        this.albumes = albumes;
    }
    // Paso 11
    public void anadirAlbum(Album album) {
        albumes.add(album);
        album.setArtista(this);
    }
    @Override
    public String toString() {
        return nombre + " (" + pais + ")";
    }
}
package es.fplumara.dam.ad.p21;
import es.fplumara.dam.ad.p21.model.*;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.hibernate.LazyInitializationException;

import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Principal {

    // Registro de mensajes de Hibernate: lo guardamos para poder bajarle el volumen
    private static final Logger LOG_HIBERNATE = Logger.getLogger("org.hibernate");

    public static void main(String[] args) {
        // Solo queremos ver errores graves de Hibernate, no sus mensajes informativos
        LOG_HIBERNATE.setLevel(Level.SEVERE);

        try (EntityManagerFactory emf = Persistence.createEntityManagerFactory("p21")) {
            System.out.println("--- Base de datos preparada ---");
            // Paso 6
            mostrarDiscografia(emf, 1L);
            // Paso 7
            mostrarCancion(emf, 6L);
            // Paso 9
            probarFueraDelEntityManager(emf, 2L);
            // Paso 10
            mostrarColaboraciones(emf, 2L);
            // Paso 11
            Long idNuevo = darDeAltaArtista(emf);
            mostrarDiscografia(emf, idNuevo);
        }
    }

    /// @param emf
    /// @param idArtista
    // Paso 6
    private static void mostrarDiscografia(EntityManagerFactory emf, Long idArtista)
    {
        System.out.println();
        System.out.println("--- Discografía del artista " + idArtista + " ---");
        try (EntityManager em = emf.createEntityManager()) {
            Artista artista = em.find(Artista.class, idArtista);
            System.out.println("Artista: " + artista);
            List<Album> albumes = artista.getAlbumes();
            for (int i = 0; i < albumes.size(); i++) {
                Album album = albumes.get(i);
                System.out.println(" Álbum: " + album);
                List<Cancion> canciones = album.getCanciones();
                for (int j = 0; j < canciones.size(); j++) {
                    System.out.println(" " + canciones.get(j));
                }
            }
        }
    }
    // Paso 7
    private static void mostrarCancion(EntityManagerFactory emf, Long idCancion) {
        System.out.println();
        System.out.println("--- Canción " + idCancion + " ---");
        try (EntityManager em = emf.createEntityManager()) {
            Cancion cancion = em.find(Cancion.class, idCancion);
            System.out.println("Canción: " + cancion.getTitulo());
            Album album = cancion.getAlbum();
            System.out.println("Álbum: " + album.getTitulo() + " (" + album.getAnio()
                    + ")");
            System.out.println("Artista: " + album.getArtista().getNombre());
        }
    }
    // Paso 9
    private static void probarFueraDelEntityManager(EntityManagerFactory emf, Long
            idArtista) {
        System.out.println();
        System.out.println("--- Álbumes fuera del EntityManager ---");
        Artista artista;
        try (EntityManager em = emf.createEntityManager()) {
            artista = em.find(Artista.class, idArtista);
        }
// Aquí el EntityManager ya está cerrado
        System.out.println("Artista: " + artista.getNombre());
        try {
            System.out.println("Número de álbumes: " + artista.getAlbumes().size());
        } catch (LazyInitializationException e) {
            System.out.println("Error: los álbumes no se habían cargado y el EntityManager ya está cerrado");
        }
    }
    // Paso 10
    private static void mostrarColaboraciones(EntityManagerFactory emf, Long idAlbum)
    {
        System.out.println();
        System.out.println("--- Colaboraciones del álbum " + idAlbum + " ---");
        try (EntityManager em = emf.createEntityManager()) {
            Album album = em.find(Album.class, idAlbum);
            System.out.println("Álbum: " + album + " de " +
                    album.getArtista().getNombre());
            List<Cancion> canciones = album.getCanciones();
            for (int i = 0; i < canciones.size(); i++) {
                Cancion cancion = canciones.get(i);
                List<Artista> colaboradores = cancion.getColaboradores();
                String linea = cancion.getPista() + ". " + cancion.getTitulo();
                if (colaboradores.size() > 0) {
                    linea = linea + " (feat. ";
                    for (int j = 0; j < colaboradores.size(); j++) {
                        if (j > 0) {
                            linea = linea + ", ";
                        }
                        linea = linea + colaboradores.get(j).getNombre();
                    }
                    linea = linea + ")";
                }
                System.out.println(linea);
            }
        }
    }
    // Paso 11
    private static Long darDeAltaArtista(EntityManagerFactory emf) {
        System.out.println();
        System.out.println("--- Alta de un artista con su álbum ---");
        Artista artista = new Artista("Inés Bakari", "España");
        Album album = new Album("Primer intento", 2026);
        artista.anadirAlbum(album);
        album.anadirCancion(new Cancion("Despertar", 1, 185));
        album.anadirCancion(new Cancion("Metro de noche", 2, 212));
        try (EntityManager em = emf.createEntityManager()) {
            em.getTransaction().begin();
            em.persist(artista);
            em.getTransaction().commit();
        }
        System.out.println("Artista guardado con id " + artista.getId());
        return artista.getId();
    }
}

package es.fplumara.dam.ad.p22.util;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

/**
 * Crea una sola fábrica de gestores de entidades para todo el programa
 * y entrega gestores nuevos cuando se piden.
 */
public class JpaUtil {

    private static EntityManagerFactory fabrica;

    // Devuelve la fábrica; la crea la primera vez que se pide
    public static EntityManagerFactory getFabrica() {
        if (fabrica == null) {
            // Los mensajes internos de Hibernate pasan por slf4j-simple (ver simplelogger.properties)
            System.setProperty("org.jboss.logging.provider", "slf4j");
            fabrica = Persistence.createEntityManagerFactory("ad-p22");
        }
        return fabrica;
    }

    // Devuelve un gestor de entidades nuevo; quien lo pide debe cerrarlo
    public static EntityManager crearGestor() {
        return getFabrica().createEntityManager();
    }

    // Cierra la fábrica al terminar el programa
    public static void cerrar() {
        if (fabrica != null && fabrica.isOpen()) {
            fabrica.close();
        }
    }
}

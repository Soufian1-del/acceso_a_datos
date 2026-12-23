package es.fplumara.dam.ad.p20;

import es.fplumara.dam.ad.p20.modelo.Moto;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.EntityTransaction;
import java.time.LocalDate;
import java.util.List;

public class Principal {
    public static void main(String[] args) {
// Hibernate escribe sus mensajes a través de SLF4J (nivel warn en simplelogger.properties)
        System.setProperty("org.jboss.logging.provider", "slf4j");
        try (EntityManagerFactory emf =
                     Persistence.createEntityManagerFactory("garaje");
             EntityManager em = emf.createEntityManager()) {
            System.out.println("Conectado al Garaje Rueda Libre");
            buscar(em, 1L);
            buscar(em, 99L);
            // Paso 5
            insertar(em);
            // Paso 6
            actualizarPresupuesto(em, 5L, 310.0);
            // Paso 7
            borrar(em, 3L);
            buscar(em, 3L);
            // Paso 8
            listar(em);
        }
    }
    private static void buscar(EntityManager em, Long id) {
        Moto moto = em.find(Moto.class, id);
        if (moto == null) {
            System.out.println("No hay ninguna moto con id " + id);
        } else {
            System.out.println("Encontrada: " + moto);
        }
    }
    // Paso 5
    private static void insertar(EntityManager em) {
        Moto nueva = new Moto("7314 LDF", "Kalima", "Scooter 125", 125,
                "Nadia Ouali", LocalDate.of(2026, 12, 2), 95.0);
        EntityTransaction tx = em.getTransaction();
        tx.begin();
        em.persist(nueva);
        tx.commit();
        System.out.println("Moto registrada con id " + nueva.getId() + ": " + nueva);
    }
    // Paso 6
    private static void actualizarPresupuesto(EntityManager em, Long id, double
            nuevoPresupuesto) {
        EntityTransaction tx = em.getTransaction();
        tx.begin();
        Moto moto = em.find(Moto.class, id);
        moto.setPresupuesto(nuevoPresupuesto);
        tx.commit();
        System.out.println("Presupuesto actualizado: " + moto);
    }
    // Paso 7
    private static void borrar(EntityManager em, Long id) {
        EntityTransaction tx = em.getTransaction();
        tx.begin();
        Moto moto = em.find(Moto.class, id);
        em.remove(moto);
        tx.commit();
        System.out.println("Moto borrada: " + moto.getMatricula());
    }
    // Paso 8
    private static void listar(EntityManager em) {
        List<Moto> motos = em.createQuery("SELECT m FROM Moto m ORDER BY m.id",
                        Moto.class)
                .getResultList();
        System.out.println("Motos en el garaje: " + motos.size());
        for (Moto moto : motos) {
            System.out.println(moto);
        }
    }
}

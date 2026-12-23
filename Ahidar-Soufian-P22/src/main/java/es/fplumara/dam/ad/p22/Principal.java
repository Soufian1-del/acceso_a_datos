package es.fplumara.dam.ad.p22;
import es.fplumara.dam.ad.p22.modelo.Tarea;
import es.fplumara.dam.ad.p22.util.JpaUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.time.LocalDate;
public class Principal {
    public static void main(String[] args) {
        try {
            comprobarConexion();
            paso1();
            paso2();
            paso3();
            paso4();
            paso5();
            paso6();
            paso7();
        } finally {
            JpaUtil.cerrar();
        }
    }
    // Lee la tarea 1 para comprobar que la conexión y la entidad funcionan
    private static void comprobarConexion() {
        try (EntityManager em = JpaUtil.crearGestor()) {
            Tarea tarea = em.find(Tarea.class, 1L);
            System.out.println("Conexión correcta. " + tarea);
        }
    }
    // Paso 1
// Indica si el gestor está vigilando el objeto
    private static void mostrarEstado(EntityManager em, Tarea tarea) {
        System.out.println("¿Gestionada? " + em.contains(tarea));
    }
    // Paso 1
// Una tarea nueva pasa a gestionada con persist
    private static void paso1() {
        System.out.println();
        System.out.println("=== Paso 1. Guardar una tarea nueva ===");
        try (EntityManager em = JpaUtil.crearGestor()) {
            Tarea tarea = new Tarea("Resumen del tema 4", "Historia",
                    LocalDate.of(2027, 2, 10), 2, false);
            System.out.println("Creada con new: " + tarea);
            mostrarEstado(em, tarea);
            EntityTransaction tx = em.getTransaction();
            tx.begin();
            em.persist(tarea);
            System.out.println("Después de persist, id = " + tarea.getId());
            mostrarEstado(em, tarea);
            tx.commit();
        }
    }

    // Paso 2
// Una tarea leída con find está gestionada: sus cambios se guardan solos
    private static void paso2() {
        System.out.println();
        System.out.println("=== Paso 2. Modificar sin llamar a ningún método===");
        try (EntityManager em = JpaUtil.crearGestor()) {
            EntityTransaction tx = em.getTransaction();
            tx.begin();
            Tarea tarea = em.find(Tarea.class, 3L);
            System.out.println("Leída: " + tarea);
            mostrarEstado(em, tarea);
            tarea.setCompletada(true);
            System.out.println("Cambio hecho en el objeto. Confirmando...");
            tx.commit();
            System.out.println("Después de commit: " + tarea);
        }
    }
    // Paso 3
// flush envía los cambios pendientes antes del commit
    private static void paso3() {
        System.out.println();
        System.out.println("=== Paso 3. Adelantar el SQL con flush ===");
        try (EntityManager em = JpaUtil.crearGestor()) {
            EntityTransaction tx = em.getTransaction();
            tx.begin();
            Tarea tarea = em.find(Tarea.class, 4L);
            tarea.setHorasEstimadas(6);
            System.out.println("Antes de flush");
            em.flush();
            System.out.println("Después de flush");
            tx.commit();
            System.out.println("Después de commit");
        }
    }
    // Paso 4
// Una tarea separada con detach ya no guarda sus cambios
    private static void paso4() {
        System.out.println();
        System.out.println("=== Paso 4. Separar una tarea con detach ===");
        try (EntityManager em = JpaUtil.crearGestor()) {
            EntityTransaction tx = em.getTransaction();
            tx.begin();
            Tarea tarea = em.find(Tarea.class, 5L);
            em.detach(tarea);
            mostrarEstado(em, tarea);
            tarea.setTitulo("Título cambiado después de detach");
            tx.commit();
            System.out.println("En memoria: " + tarea.getTitulo());
        }
        try (EntityManager em2 = JpaUtil.crearGestor()) {
            Tarea enBaseDatos = em2.find(Tarea.class, 5L);
            System.out.println("En la base de datos: " + enBaseDatos.getTitulo());
        }
    }
    // Paso 5
// clear separa todas las tareas que vigila el gestor
    private static void paso5() {
        System.out.println();
        System.out.println("=== Paso 5. Separar todo con clear ===");
        try (EntityManager em = JpaUtil.crearGestor()) {
            Tarea tarea6 = em.find(Tarea.class, 6L);
            Tarea tarea7 = em.find(Tarea.class, 7L);
            mostrarEstado(em, tarea6);
            mostrarEstado(em, tarea7);
            em.clear();
            System.out.println("Después de clear:");
            mostrarEstado(em, tarea6);
            mostrarEstado(em, tarea7);
        }
    }
    // Paso 6
// merge copia una tarea separada en otra gestionada
    private static void paso6() {
        System.out.println();
        System.out.println("=== Paso 6. Volver a gestionar con merge ===");
        Tarea tarea;
        try (EntityManager em = JpaUtil.crearGestor()) {
            tarea = em.find(Tarea.class, 8L);
        }
// Al cerrar el gestor, la tarea queda separada
        tarea.setHorasEstimadas(4);
        try (EntityManager em2 = JpaUtil.crearGestor()) {
            EntityTransaction tx = em2.getTransaction();
            tx.begin();
            Tarea gestionada = em2.merge(tarea);
            System.out.print("Original -> ");
            mostrarEstado(em2, tarea);
            System.out.print("Devuelta por merge -> ");
            mostrarEstado(em2, gestionada);
            System.out.println("¿Es el mismo objeto? " + (tarea == gestionada));
            tx.commit();
            System.out.println("Guardada: " + gestionada);
        }
    }
    // Paso 7
// remove marca la tarea como eliminada; se borra al confirmar
    private static void paso7() {
        System.out.println();
        System.out.println("=== Paso 7. Borrar con remove ===");
        try (EntityManager em = JpaUtil.crearGestor()) {
            EntityTransaction tx = em.getTransaction();
            tx.begin();
            Tarea tarea = em.find(Tarea.class, 9L);
            if (tarea == null) {
                System.out.println("La tarea 9 ya no existe. Vuelve a ejecutar init.sql.");
                        tx.commit();
            } else {
                em.remove(tarea);
                mostrarEstado(em, tarea);
                tx.commit();
                Tarea buscada = em.find(Tarea.class, 9L);
                System.out.println("Buscada después de borrar: " + buscada);
            }
        }
    }
}
import jakarta.persistence.EntityManager;

public class Main {
    public static void main(String[] args) {

        EntityManager em = JPAUtil.getEntityManager();

        try {
            em.getTransaction().begin();

            User u = new User("Adarsh", "adarsh69.temp@gmail.com");
            em.persist(u);

            em.getTransaction().commit();
            System.out.println("User Saved: " + u.getId());

        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
            JPAUtil.close();
        }
    }
}

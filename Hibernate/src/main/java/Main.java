import org.hibernate.Session;

public class Main {
    public static void main(String[] args) {
        Session s = HibernateUtil.getCurrentSession();

        try{
            User u = new User("Adarsh", "adarsh69.temp@gmail.com");
            s.beginTransaction();
            s.persist(u);
            s.getTransaction().commit();
            System.out.println("User Saved: " + u.getId());
        }
        catch(Exception e){
            e.printStackTrace();
        }
        finally {
            HibernateUtil.close();
        }
    }
}

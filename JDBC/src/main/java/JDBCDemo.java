import java.sql.*;

public class JDBCDemo {
    private static final String url = "jdbc:mysql://localhost:3306/mydb",
            user = "root",
            password = "6969";

    public static void main(String[] args) {
        try(Connection con = DriverManager.getConnection(url, user, password)) {
            System.out.println("Connected to Database.");

//            insertStudent(con, "Adarsh", "adarsh@gmail.com");
//            insertStudent(con, "Raj", "raj123@gmail.com");
//
//            updateStudent(con, 2, "sumit", "sumitabc@gmail.com");
//
//            deleteStudent(con, 1);
//            deleteStudent(con, 2);

            getStudents(con);
        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    private static void insertStudent(Connection con, String name, String email){
        String query = "INSERT INTO Students(name, email) VALUES ('" + name + "' , '" + email + "')";
        try(Statement stm = con.createStatement()){
            int rows = stm. executeUpdate(query);
            System.out.println("Inserted: " + rows);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static void getStudents(Connection con){
        String query = "SELECT * FROM Students";
        try(Statement stm = con.createStatement()){
            java.sql.ResultSet res = stm.executeQuery(query);

            while(res.next()){
                System.out.println("id = " + res.getInt("id") + " name = " + res.getString("name") + " email = " + res.getString("email"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static void updateStudent(Connection con, int id, String name, String email){
        String query = "UPDATE Students SET name = ?, email = ? WHERE id = ?";

        try(PreparedStatement stm = con.prepareStatement(query)){
            stm.setString(1, name);
            stm.setString(2, email);
            stm.setInt(3, id);

            int row = stm.executeUpdate();
            System.out.println(row + " rows Affected.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static void deleteStudent(Connection con, int id){
        String query = "DELETE FROM Students WHERE id = " + id;
        try(Statement stm = con.createStatement()){
            int row = stm.executeUpdate(query);
            System.out.println(row + " rows Affected.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

import java.sql.*;

public class TransactionsDemo {
    private static final String url = "jdbc:mysql://localhost:3306/mydb",
            user = "root",
            password = "6969";

    public static void main(String[] args) {
        try(Connection connection = DriverManager.getConnection(url, user, password)) {
            System.out.println("Connected to Database.");

            connection.setAutoCommit(false); // tur ned off auto commit

            try{
                int orderId = insertOrder(connection, 101, "Adarsh", 2000.0);

                insertItems(connection, orderId, "Laptop", 1, 2000.0);

                connection.commit();
                System.out.println("Transaction Completed.");

            }catch (Exception e) {
                connection.rollback();
                System.out.println("Operation rollback successful.");
                e.printStackTrace();
            }finally {
                connection.setAutoCommit(true);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static void insertItems(Connection connection, int orderId, String prod_name, int quantity, double price) {
        String sql = "INSERT INTO Items(Order_id, prod_name,quantity, price) VALUES (?, ?, ?, ?)";
        try(PreparedStatement stm = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stm.setInt(1, orderId);
            stm.setString(2, prod_name);
            stm.setInt(3, quantity);
            stm.setDouble(4, price);

            //int x = 10/ 0;

            int rows = stm.executeUpdate();
            System.out.println("Inserted items into Items : " + rows);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static int insertOrder(Connection connection, int userId, String name, double amount) {
        String sql = "INSERT INTO Orders(user_id, customer_name,total_amount) VALUES (?, ?, ?)";
        try(PreparedStatement stm = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){
            stm.setInt(1, userId);
            stm.setString(2, name);
            stm.setDouble(3, amount);

            int rows = stm.executeUpdate();
            System.out.println("Inserted items into orders : " + rows);

            try(ResultSet res = stm.getGeneratedKeys()){
                if(res.next()){
                    int orderId = res.getInt(1);
                    System.out.println("Order id = " + orderId);
                    return orderId;
                }else {
                    throw new SQLException("Order id not Generated.");
                }
            }
        }
        catch (SQLException e){
            throw new RuntimeException(e);
        }
    }
}

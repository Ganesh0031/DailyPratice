import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DeleteApp {
    public static void main(String[] args) {
        Connection connection=null;
        Statement statement=null;
        try{
            String url="jdbc:mysql:///Practice";
            String username="root";
            String password="@Ganu0031";
            connection= DriverManager.getConnection(url,username,password);
            statement =connection.createStatement();
            String salDelteQuery="Delete from student where sid=2";
            int rowAffected=statement.executeUpdate(salDelteQuery);
            System.out.println("No of row Affected "+rowAffected);

        } catch (SQLException se) {
            se.printStackTrace();
        }
        catch (Exception e){
            e.printStackTrace();
        }
    }

}

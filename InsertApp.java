import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class InsertApp {
    public static void main(String[] args) {
        Connection connection=null;
        Statement statement=null;
        try{
            String Url="jdbc:mysql:///Practice";

            String username="root";
            String password="@Ganu0031";
            connection= DriverManager.getConnection(Url,username,password);
            statement= connection.createStatement();
            String sqlInsertQuery="Insert into student (sname,sage,saddress)"+"values('Ganesh',44,'warkhed'),('Shyam',20,'Nashik')";
            int rowAfftected=statement.executeUpdate(sqlInsertQuery);
            System.out.println("The row Affectec in the "+rowAfftected);

        }
        catch (Exception e){
            System.out.println(e);
        }
    }
}

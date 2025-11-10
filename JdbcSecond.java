import java.sql.*;

public class JdbcSecond {
    public static void main(String[] args) {
        Connection connection=null;
        Statement statement=null;
        ResultSet resultSet=null;
        try {
            String url = "jdbc:mysql:///Practice";
            String username = "root";
            String password = "@Ganu0031";
            connection= DriverManager.getConnection(url,username,password);
            statement=connection.createStatement();
            System.out.println("Statemenet object is Created");
            String sqlQuery="Select sid,sname,sage,saddress from student";
            resultSet= statement.executeQuery(sqlQuery);
            System.out.println("ResultSet object Created...");
            System.out.println("SID\tSNAME\tSAGE\tSADDRESS");
            while(resultSet.next()){
                Integer id=resultSet.getInt("sid");
                String name=resultSet.getString("sname");
                int age=resultSet.getInt("sage");
                String address=resultSet.getString("saddress");
                System.out.println(id +"\t" + name+ "\t"+ age+"\t"+ address);

            }
        } catch (SQLException sq){
            sq.printStackTrace();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            }
            catch (Exception e){
                e.printStackTrace();
            }


        }

    }
}

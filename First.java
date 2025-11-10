import java.sql.*;

public class First {
    public static void main(String[] args) throws SQLException {
        Connection connection=null;
        Statement statement=null;
        ResultSet resultSet=null;
        try {
            //load the register driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Connection successfully");
            //Establish the connection with database.
            String url="jdbc:mysql://localhost:3306/Practice";
            String userName="root";
            String password="@Ganu0031";
            connection=DriverManager.getConnection(url,userName,password);
            System.out.println(connection.getClass().getName());
            //step 3: Create statement Object and send the query
            String sqlSelectQuery="Select sid,sname,sage,saddress from student";
            statement=connection.createStatement();
            resultSet=statement.executeQuery(sqlSelectQuery);
            System.out.println(resultSet.getClass().getName());
            System.out.println("SID\tSNAME\tSAGE\tSADDRESS");
            //step 4: Process the resulste
            while (resultSet.next()){
               Integer id=  resultSet.getInt(1);
               String name= resultSet.getString(2);
               Integer age= resultSet.getInt(3);
                String address= resultSet.getString(4);
                System.out.println('\t'+id+'\t'+name+'\t'+age+'\t'+address);
            }


        }
        catch(ClassNotFoundException e) {
            e.printStackTrace();
        }
        finally {
            if(connection!=null){
                try{
                    connection.close();
                }
                catch (SQLException se){
                    se.printStackTrace();
                }

            }
        }
    }
}

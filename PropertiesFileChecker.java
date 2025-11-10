import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertiesFileChecker {
    public static void main(String[] args) throws IOException {
        FileInputStream fil=new FileInputStream("application.properties");
        Properties p=new Properties();
        p.load(fil);
        String url=p.getProperty("url");
        String username=p.getProperty("username");
        String password=p.getProperty("password");
        System.out.println("Url :"+ url + "  Username : "+ username +"Password : "+password );
    }
}

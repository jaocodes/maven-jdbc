import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

public class JDBCPostgres {
    public static void main(String[] args) {
        try{
            String url = "jdbc:postgresql://localhost:5432/dev";
            Properties props = new Properties();
            props.setProperty("user", "dev");
            props.setProperty("password", "dev");
            Connection conn = DriverManager.getConnection(url, props);

            System.out.println("Conexão realizada com sucesso");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}

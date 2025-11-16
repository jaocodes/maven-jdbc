import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

public class ConnFactory {
    private static Connection conn;

    public static void connect(){
        try {
            if (conn == null){
                String url = "jdbc:postgresql://localhost:5432/dev";
                Properties props = new Properties();
                props.setProperty("user", "dev");
                props.setProperty("password", "dev");
                conn = DriverManager.getConnection(url, props);

                System.out.println("Conexão realizada com sucesso");
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static Connection getConnection(){
        return  conn;
    }
}

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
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

            String sqlString = "INSERT INTO public.persons (name, age) VALUES (?, ?);";
            String name = "Jhon";
            Integer age = 29;

            PreparedStatement pst = conn.prepareStatement(sqlString);
            pst.setString(1, name);
            pst.setInt(2,age);

            pst.execute();

            System.out.println("Registro inserido com sucesso");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}

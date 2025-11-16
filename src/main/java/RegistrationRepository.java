import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

public class RegistrationRepository {
    private Connection conn;

    public RegistrationRepository(){
        conn = ConnFactory.getConnection();
    }

    public void include(Registration register){
        String sqlString = "INSERT INTO public.persons (name, age) VALUES (?, ?);";
        try{
            PreparedStatement pst = conn.prepareStatement(sqlString);
            pst.setString(1, register.getName());
            pst.setInt(2, register.getAge());

            pst.execute();
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }

    public void change(Registration register){}

    public void delete(Integer registerId){}

    public List<Registration> getList(){
        return null;
    }

    public Registration find(){
        return null;
    }
}

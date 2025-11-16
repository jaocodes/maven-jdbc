import java.sql.Connection;
import java.util.List;

public class RegistrationRepository {
    private Connection conn;

    public RegistrationRepository(){
        conn = ConnFactory.getConnection();
    }

    public void save(Registration register){}

    public void change(Registration register){}

    public void delete(Integer registerId){}

    public List<Registration> getList(){
        return null;
    }

    public Registration find(){
        return null;
    }
}

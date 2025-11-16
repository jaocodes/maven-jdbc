import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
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

    public void change(Registration register){
        String sqlString = "UPDATE public.persons SET name=?, age=? WHERE id=?";
        try{
            PreparedStatement pst = conn.prepareStatement(sqlString);
            pst.setString(1, register.getName());
            pst.setInt(2, register.getAge());
            pst.setInt(3,register.getId());

            pst.execute();
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }

    public void delete(Integer registerId){
        String sqlString = "DELETE FROM public.persons WHERE id=?";
        try {
            PreparedStatement pst = conn.prepareStatement(sqlString);
            pst.setInt(1, registerId);
            pst.execute();
            System.out.println("Registro excluído com sucesso!");
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    public List<Registration> getList(){
        List<Registration> list = new ArrayList<>();
        String sqlString = "SELECT * FROM public.persons";
        try{
            PreparedStatement pst = conn.prepareStatement(sqlString);
            ResultSet result = pst.executeQuery();
            while(result.next()){
                int id = result.getInt("id");
                String name = result.getString("name");
                int age = result.getInt("age");

                Registration register = new Registration();
                register.setId(id);
                register.setName(name);
                register.setAge(age);
                list.add(register);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public Registration findById(Integer registerId){
        Registration register = null;
        String sqlString = "SELECT * FROM public.persons WHERE id=?";
        try{
            PreparedStatement pst = conn.prepareStatement(sqlString);
            pst.setInt(1, registerId);
            ResultSet result = pst.executeQuery();
            if(result.next()){
                int id = result.getInt("id");
                String name = result.getString("name");
                int age = result.getInt("age");

                register = new Registration();
                register.setId(id);
                register.setName(name);
                register.setAge(age);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return register;
    }
}

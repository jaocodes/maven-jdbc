import java.util.List;

public class RegistrationSystem {

    public static void main(String[] args) {
        ConnFactory.connect();
        RegistrationRepository repository = new RegistrationRepository();
//        Registration register = new Registration();
//        register.setName("New name");
//        register.setAge(60);
//        register.setId(3);
//
//        repository.include(register);
//        repository.change(register);
//        repository.delete(3);
//        List<Registration> list = repository.getList();
//
//        list.forEach(r-> System.out.println(r.getId() + " " + r.getName()+ " "+ r.getAge()));

        Registration newRegister = repository.findById(1);

        if (newRegister != null){
            System.out.println(newRegister.getId() + " " + newRegister.getName()+ " "+ newRegister.getAge());
        }else{
            System.out.println("Cadastro não encontrado");
        }

    }
}

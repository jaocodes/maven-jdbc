public class RegistrationSystem {

    public static void main(String[] args) {
        ConnFactory.connect();
        RegistrationRepository repository = new RegistrationRepository();
        Registration register = new Registration();
        register.setName("New name");
        register.setAge(60);
        register.setId(3);

//        repository.include(register);
//        repository.change(register);
        repository.delete(3);
    }
}

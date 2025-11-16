public class RegistrationSystem {

    public static void main(String[] args) {
        ConnFactory.connect();
        RegistrationRepository repository = new RegistrationRepository();
        Registration register = new Registration();
        register.setName("Novo nome");
        register.setAge(50);

        repository.save(register);



    }
}

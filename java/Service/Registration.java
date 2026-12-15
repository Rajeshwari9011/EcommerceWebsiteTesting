package Service;

public class Registration {

    public String register(RegistrationDetails user) {

        if (user.getUsername() == null ||
            user.getEmail() == null ||
            user.getPassword() == null ||
            user.getUsername().isEmpty() ||
            user.getEmail().isEmpty() ||
            user.getPassword().isEmpty()) {

            return "Registration Failed";
        } else {
            return "Registration Successful";
        }
    }
}

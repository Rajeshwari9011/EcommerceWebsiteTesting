package Service;

public class Login {

    public String login(LoginDetails user) {

        if ("admin".equals(user.getUsername()) &&
            "12345".equals(user.getPassword())) {

            return "Login Successful";
        } else {
            return "Login Failed";
        }
    }
}

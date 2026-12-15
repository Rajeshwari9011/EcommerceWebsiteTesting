package Service;


public class Logout {

    private boolean loginStatus;

    public Logout(boolean loginStatus) {
        this.loginStatus = loginStatus;
    }

    public boolean getLoginStatus() {
        return loginStatus;
    }

    public String logout() {

        if (loginStatus) {
            loginStatus = false;
            return "Logout Successful";
        } else {
            return "User is not logged in";
        }
    }
}

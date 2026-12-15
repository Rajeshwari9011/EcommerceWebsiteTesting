import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

import Service.Login;
import Service.LoginDetails;

public class LoginTest {

    @BeforeMethod
    public void initialize() {
        System.out.println("\nLogin Test Started");
    }

    @Test
    public void validLogin() {
        LoginDetails user = new LoginDetails("admin", "12345");
        Login l = new Login();

        String result = l.login(user);

        System.out.println(result);
        Assert.assertEquals(result, "Login Successful");
    }

    @Test
    public void invalidLogin() {
        LoginDetails user = new LoginDetails("admin", "wrong");
        Login l = new Login();

        String result = l.login(user);

        System.out.println(result);
        Assert.assertEquals(result, "Login Failed");
    }

    @AfterClass
    public void close() {
        System.out.println("Login Testing Completed");
    }
}
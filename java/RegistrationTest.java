import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

import Service.Registration;
import Service.RegistrationDetails;

public class RegistrationTest {

    @BeforeMethod
    public void initialize() {
        System.out.println("\nRegistration Test Started");
    }

    @Test
    public void validRegistration() {
        RegistrationDetails user =
            new RegistrationDetails("Shruti", "shruti@gmail.com", "12345");

        Registration r = new Registration();
        String result = r.register(user);

        System.out.println(result);
        Assert.assertEquals(result, "Registration Successful");
    }

    @Test
    public void invalidRegistration() {
        RegistrationDetails user =
            new RegistrationDetails("", "shruti@gmail.com", "12345");

        Registration r = new Registration();
        String result = r.register(user);

        System.out.println(result);
        Assert.assertEquals(result, "Registration Failed");
    }

    @AfterClass
    public void close() {
        System.out.println("Registration Testing Completed");
    }
}
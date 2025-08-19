package tests;

import org.testng.annotations.Test;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class LoginTest extends BaseTest {

    @Test
    public void validLogin() {
        loginPage.login("standard_user", "secret_sauce");
        assertTrue("User should be redirected to /inventory.html after login",
                loginPage.isLoginSuccessful());
    }

    @Test
    public void loginWithEmptyInput() {
        loginPage.login("", "");
        assertFalse("User should not be able to login with empty credentials",
                loginPage.isLoginSuccessful());
    }

    @Test
    public void loginWithInvalidCredentials() {
        loginPage.login("user", "password");
        assertFalse("User should not be able to login with invalid credentials",
                loginPage.isLoginSuccessful());
    }

    @Test
    public void loginWithoutUsername() {
        loginPage.login("", "secret_sauce");
        assertFalse("User should not be able to login without username",
                loginPage.isLoginSuccessful());
    }

    @Test
    public void loginWithoutPassword() {
        loginPage.login("standard_user", "");
        assertFalse("User should not be able to login without password",
                loginPage.isLoginSuccessful());
    }
}

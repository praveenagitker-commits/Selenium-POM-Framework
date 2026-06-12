package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.LoginPage;
import pageObjects.UserPage;
import utilities.BaseClass;

public class LoginTest extends BaseClass {

    @Test
    public void verifyValidLogin() {

        LoginPage lp = new LoginPage(driver);

        lp.login("student", "Password123");

        UserPage up = new UserPage(driver);

        Assert.assertTrue(
                up.getCurrentURL()
                        .contains("logged-in-successfully"));

        Assert.assertTrue(
                up.isSuccessMessageDisplayed());

        Assert.assertTrue(
                up.isLogoutButtonDisplayed());

        System.out.println("Login Successful");
    }
}
package tests;

import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void checkLogin() {
        loginPage
                .openPage()
                .login();
        productsPage
                .checkPageOpen()
                .checkSizeCollections()
                .checkColorElements()
                .checkTexts();
    }
}

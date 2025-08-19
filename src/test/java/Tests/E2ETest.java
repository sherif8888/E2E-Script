package Tests;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(ExtentReportListener.class)
public class E2ETest extends BaseTest {

    @Test(dataProvider = "checkoutData", dataProviderClass = TestDataProvider.class)
    public void testEndToEndCheckout(String username, String password,
                                     String firstName, String lastName, String postalCode) {

        //Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        loginPage.clickLoginButton();

        //Inventory - Add Products to Cart
        HomePage homePage = new HomePage(driver);
        homePage.addBackpackToCart();
        homePage.addBikeLightToCart();
        homePage.clickCartIcon();

        // Checkout
        CartPage cartPage = new CartPage(driver);
        cartPage.clickCheckout();

        //Checkout Fill Information
        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.enterFirstName(firstName);
        checkoutPage.enterLastName(lastName);
        checkoutPage.enterPostalCode(postalCode);
        checkoutPage.clickContinue();

        // Checkout  Overview
        CheckoutOverviewPage overviewPage = new CheckoutOverviewPage(driver);
        overviewPage.clickFinish();

        // Checkout Verify Success

        CheckoutCompletePage completePage = new CheckoutCompletePage(driver);
        Assert.assertEquals(completePage.getCompleteMessage().toLowerCase(),
                "thank you for your order!"
        );
    }
}

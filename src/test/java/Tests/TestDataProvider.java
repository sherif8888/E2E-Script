package Tests;

import org.testng.annotations.DataProvider;

public class TestDataProvider {

    @DataProvider(name = "checkoutData")
    public static Object[][] checkoutData() {
        return new Object[][] {
                {"standard_user", "secret_sauce", "Sherif", "QA", "12345"},
            //    {"locked_out_user", "secret_sauce", "Ali", "Ahmed", "54321"},
         //       {"problem_user", "secret_sauce", "John", "Doe", "67890"}
        };
    }
}

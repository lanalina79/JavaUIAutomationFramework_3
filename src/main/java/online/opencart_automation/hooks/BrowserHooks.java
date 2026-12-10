package online.opencart_automation.hooks;

import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeAll;
import online.opencart_automation.managers.DriverManager;

public class BrowserHooks {
    @BeforeAll
    public static void beforeAllTheTestsAreExecute(){
        System.out.println("Te test engine started - executed only once");
    }

    @Before
    public void beforeEachTheTestsAreExecute(){
        System.out.println("The test has been started");
    }

    @After
    public void closeBrowser(){
        DriverManager.getInstance().tearDownForDriver();
    }

    @AfterAll
    public static void afterAllTheTestsAreExecute(){
        System.out.println("After all the tests have been executed");
    }
}

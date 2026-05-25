package hooks;

import base.ConfigLoader;
import base.DriverSetup;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class Hooks {

    @Before
    public void setUp() {
        String browser = ConfigLoader.getInstance().getBrowser();
        boolean headless = ConfigLoader.getInstance().isHeadless();
        DriverSetup.setDriver(browser, headless);
        WebDriver driver = DriverSetup.getDriver();
        driver.get(ConfigLoader.getInstance().getUrl());
    }

    @After
    public void tearDown(Scenario scenario) {
        WebDriver driver = DriverSetup.getDriver();
        if (driver != null) {
            if (scenario.isFailed()) {
                final byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                scenario.attach(screenshot, "image/png", scenario.getName() + "_failure");
            }
            DriverSetup.quitDriver();
        }
    }
}

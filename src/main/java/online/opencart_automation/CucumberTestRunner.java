package online.opencart_automation;


import io.cucumber.junit.Cucumber;
import org.junit.runner.RunWith;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/main/java/online/opencart_automation/features",
        glue ="online.opencart_automation",//pentru linkuirea cu pasii definite
        tags =""    ,
        plugin = {"pretty","html:target/cucumber-reports"}//pentru generarea rapoartelor
)
public class CucumberTestRunner {
}

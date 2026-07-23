package base;

import org.testng.annotations.*;
import utils.DriverManager;
import utils.ConfigReader;


public class BaseTest {

    @BeforeMethod
    public void setup(){
        DriverManager.initDriver();
        DriverManager.getDriver().get(ConfigReader.get("url"));
    }

    @AfterMethod
    public void teardown(){
        DriverManager.quitDriver();
    }
}

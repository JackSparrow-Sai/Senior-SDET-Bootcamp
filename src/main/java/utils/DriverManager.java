package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.sql.Driver;

public class DriverManager {

    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    public static void initDriver(){
        driver.set(new ChromeDriver());
        getDriver().manage().window().maximize();
    }
    public static WebDriver getDriver(){
        return driver.get();
    }
    public static void quitDriver(){
        getDriver().quit();
        driver.remove();
    }
}

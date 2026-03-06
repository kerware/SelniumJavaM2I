package saucedemo;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.IOException;
import java.time.Duration;



public class TestSauceDemo {

    private WebDriver _driver;

    @BeforeEach
    public void preparationDriver() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        //options.addArguments("--headless=new");
        _driver = new ChromeDriver( options );
        _driver.manage().window().maximize();
        _driver.manage().timeouts().implicitlyWait( Duration.ofSeconds(15));
    }

    @AfterEach
    public void finalisationDriver() {
        _driver.quit();
    }

    @Test
    public void testMauvaiseAuthentification() throws IOException {
        // Arrange
        PageLogin page = new PageLogin( _driver );
        page.ouvrir();
        // Act
        page.seConnecter( "xxxxx" , "secret_sauce");
        // Assert
        String messageAttendu = "Epic sadface: Username and password do not match any user in this service";
        page.verifierMessageErreur( messageAttendu );
        page.captureScreenShot("ecran-apres-mauvaise-authentification");

    }






}

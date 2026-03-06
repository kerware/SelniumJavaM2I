package saucedemo;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.commons.io.FileUtils;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class TestAuthentication {

    public static final String BASE_URL = "https://www.saucedemo.com";
    private WebDriver _driver;


    @BeforeEach
    public void setUp() {
        // Télécharge le dernier chromedriver à jour
        WebDriverManager.chromedriver().setup();
        //
        _driver = new ChromeDriver();
        _driver.manage().window().maximize();
        _driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        _driver.get( BASE_URL );
    }

    public void log( String message ) {
        System.out.println( new Date().toString()+" : " + message );
    }

    public void captureScreenShot( String message ) throws IOException {
        File scrFile = ((TakesScreenshot) _driver).getScreenshotAs(OutputType.FILE);
        FileUtils.copyFile(scrFile, new File( message+".png"));
    }


    public void authenticate( String susername, String spassword ) {
        WebElement username = _driver.findElement(By.xpath("//input[ @data-test='username']"));
        WebElement password = _driver.findElement(By.xpath("//input[ @data-test='password']"));
        WebElement login = _driver.findElement(By.xpath("//input[@data-test='login-button']"));

        // Act
        log("Saisie du username et du mot de passe");
        // Saisir standard_user dans le change username
        username.sendKeys(susername );
        // Saisir standard_user dans le change username
        password.sendKeys(spassword );
        login.click();

    }

    @Test
    public void loginAsStandardUser() throws IOException {
        captureScreenShot("debut-test-authentication");
        // Arrange

        authenticate( "standard_user", "secret_sauce");

        // Assert Product page
        log("Attente de la page inventory.html");
        WebDriverWait wait = new WebDriverWait(_driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.urlContains("/inventory.html"));

        boolean onInventoryPage = _driver.getCurrentUrl().contains("inventory.html");
        assertTrue( onInventoryPage );
        captureScreenShot("fin-test-authentication");

    }

    @Test
    void utiliserListeDesOnglets() throws InterruptedException, IOException {
      

            //_driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
            //_driver.manage().window().maximize();

            _driver.get("https://www.google.com");

            _driver.switchTo().newWindow(WindowType.TAB);
            _driver.get("https://www.wikipedia.org");

            List<String> onglets = new ArrayList<>(_driver.getWindowHandles());

            // Attention : l'ordre est souvent correct ici, mais il vaut mieux
            // mémoriser explicitement les handles si on veut du robuste.
            _driver.switchTo().window(onglets.get(0));
            System.out.println("Onglet 0 : " + _driver.getTitle());
            Thread.sleep(2000);
            captureScreenShot("google-screen");

            _driver.switchTo().window(onglets.get(1));
            System.out.println("Onglet 1 : " + _driver.getTitle());
            Thread.sleep(2000);
            captureScreenShot("wikipedia-screen");
    }


    public void sortProductsByOption( String option ) {
        WebElement select = _driver.findElement( By.xpath("//select[ @data-test='product-sort-container']"));
        Select sortSelect = new Select( select );

        select.click();
        sortSelect.selectByVisibleText( option );
    }

    
    @Test
    public void testCanSortProductsByAscPrice() {

        authenticate( "standard_user" , "secret_sauce");
        sortProductsByOption("Price (low to high)");

        //sortSelect.selectByIndex(3);
        //sortSelect.selectByValue("lohi");

        List<WebElement> pricesList = _driver.findElements(By.xpath("//div[ @data-test='inventory-item-price']"));
        int nbPrix = pricesList.size();
        List<String> pricesStringList = new ArrayList<>();
        for( WebElement prix : pricesList ) {
            pricesStringList.add( prix.getText() );
        }

        assertTrue( isSortedAscending( pricesStringList ));
    }

    public static boolean isSortedAscending(List<String> prices) {
        List<BigDecimal> values = prices.stream()
                .map(p -> new BigDecimal(p.replace("$", "")))
                .collect(Collectors.toList());

        List<BigDecimal> sortedValues = values.stream()
                .sorted()
                .collect(Collectors.toList());

        return values.equals(sortedValues);
    }
    
    @Test
    public void canDrawASquareWithSeleniumActions() throws IOException {

        _driver.get( "https://www.williammalone.com/articles/create-html5-canvas-javascript-drawing-app/");
        WebElement canvas = _driver.findElement( By.xpath("//canvas[ @id='canvasSimple']"));

        Actions actions = new Actions( _driver );

        actions.clickAndHold( canvas)
                .release()
                .moveByOffset(-100,-100)
                .clickAndHold()
                .moveByOffset(200, 0 )
                .moveByOffset( 0, 200)
                .moveByOffset( -200, 0)
                .moveByOffset( 0 , -200).release().build().perform();
        captureScreenShot("dessin-carre-actions");

    }


    
    @AfterEach
    public void tearDown() {
        _driver.quit();
    }


}

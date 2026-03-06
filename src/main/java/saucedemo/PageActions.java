package saucedemo;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Date;

public class PageActions {

    private WebDriver _driver;

    public PageActions( WebDriver driver ) {
        _driver = driver;
    }

    public void cliquerSur( By element ) {
        WebDriverWait wait = new WebDriverWait( _driver , Duration.ofSeconds(5)  );
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy( element ));
        wait.until(ExpectedConditions.elementToBeClickable( element ));
        _driver.findElement( element ).click();

    }

    public void saisir( By element , String texteASaisir ) {
        WebDriverWait wait = new WebDriverWait( _driver , Duration.ofSeconds(5)  );
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy( element ));
        _driver.findElement( element ).clear();
        _driver.findElement( element ).sendKeys( texteASaisir );

    }

    public String lireTexteElement( By element ) {
        return _driver.findElement( element ).getText();
    }

    public void log( String message ) {
        System.out.println( new Date().toString()+" : " + message );
    }

    public void captureScreenShot( String message ) throws IOException {
        File scrFile = ((TakesScreenshot) _driver).getScreenshotAs(OutputType.FILE);
        FileUtils.copyFile(scrFile, new File( message+".png"));
    }
}

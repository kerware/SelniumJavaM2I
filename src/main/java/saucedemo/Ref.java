package saucedemo;

import org.openqa.selenium.By;

public class Ref  {
    public static class Login {
        public static By UTILISATEUR = By.xpath("//input[ @data-test='username']");
        public static By MOT_DE_PASSE = By.xpath("//input[ @data-test='password']");
        public static By BOUTON_LOGIN = By.xpath("//input[ @data-test='login-button']");
        public static By MESSAGE_ERREUR = By.xpath("//h3[ @data-test='error']");
    }



}

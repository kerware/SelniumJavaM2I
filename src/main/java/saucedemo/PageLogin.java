package saucedemo;

import org.openqa.selenium.WebDriver;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class PageLogin extends PageActions {

    private final String URL_PAGE="http://www.saucedemo.com";
    private WebDriver _driver;

    public PageLogin( WebDriver driver ) {
        super( driver );
        _driver = driver;
    }

    public void ouvrir() {
        _driver.get( URL_PAGE );
    }

    public void seConnecter( String utilisateur, String motdepasse ) {
         saisir( Ref.Login.UTILISATEUR , utilisateur );
         saisir( Ref.Login.MOT_DE_PASSE, motdepasse );
         cliquerSur( Ref.Login.BOUTON_LOGIN);
    }

    public String lireMessageErreur() {
        return lireTexteElement( Ref.Login.MESSAGE_ERREUR );
    }

    public void verifierMessageErreur( String messageAttendu ) {
        assertEquals( messageAttendu  ,  lireMessageErreur());
    }



}

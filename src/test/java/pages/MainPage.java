package pages;

import aquality.selenium.browser.AqualityServices;
import aquality.selenium.elements.interfaces.ILink;
import aquality.selenium.forms.Form;
import constants.LocatorConstants;
import constants.MainPageNavigation;
import org.openqa.selenium.By;

public class MainPage extends Form {

    public MainPage() {
        super(By.xpath("//h1[text()='Welcome to the-internet']"), "Main Page");
    }

    private ILink getNavigationLink(MainPageNavigation navigation) {
        return AqualityServices.getElementFactory().getLink(
                By.xpath(String.format(LocatorConstants.HREF_XPATH, navigation.getHref())),
                navigation.name()
        );
    }

    public void clickNavigationLink(MainPageNavigation navigation) {
        getNavigationLink(navigation).click();
    }
}

package pages;

import aquality.selenium.browser.AqualityServices;
import aquality.selenium.elements.interfaces.IButton;
import aquality.selenium.elements.interfaces.ILabel;
import aquality.selenium.elements.interfaces.ITextBox;
import aquality.selenium.forms.Form;
import constants.LocatorConstants;
import org.openqa.selenium.By;


public class ForgotPasswordPage extends Form {
    private static final By passwordLink = By.xpath("//div[@id='content']//a[@href=\"/forgot_password\"]");
    private final By textField = By.id("email");
    private final By retrieveBtn = By.cssSelector(".icon-2x.icon-signin");
    private ITextBox inputText = getElementFactory().getTextBox(textField, "Input email");
    private IButton forgotBtn = getElementFactory().getButton(retrieveBtn,"Button Click");
    private static final String lacname = "Internal Server Error";
    private final By errorLocator = By.xpath(String.format(LocatorConstants.PRECISE_TEXT_XPATH, lacname));
    private ILabel error = getElementFactory().getLabel(errorLocator,"Displayed");

    public ForgotPasswordPage(){
        super(passwordLink,"Forgot Password Page");
    }

    public void TextFieldDis(String email){
        inputText.clearAndType(email);
    }

    public void clickBtn(){
        forgotBtn.click();
    }
    public boolean isInternalServerDisplayed(){
        AqualityServices.getConditionalWait().waitFor(() -> error.state().isDisplayed());
        return error.state().isDisplayed();
    }

    public void naviClick(){
        AqualityServices.getBrowser().goBack();
    }
}

package tests;

import constants.MainPageNavigation;
import models.EmailData;
import org.testng.annotations.Test;
import pages.ForgotPasswordPage;
import utils.JsonUtils;

public class ForgotPasswordTest extends BaseTest {

    @Test
    public void forgotPassMultipleEmails() {
        EmailData emailData = JsonUtils.deserializeJson(JsonUtils.RESOURCES_PATH + "emails.json", EmailData.class);
        mainPage.clickNavigationLink(MainPageNavigation.PASSWORD_PAGE);
        ForgotPasswordPage forgotPasswordPage = new ForgotPasswordPage();
        for (String email : emailData.getEmails()) {
            forgotPasswordPage.TextFieldDis(email);
            forgotPasswordPage.clickBtn();
            forgotPasswordPage.isInternalServerDisplayed();
            forgotPasswordPage.naviClick();
        }
    }
}

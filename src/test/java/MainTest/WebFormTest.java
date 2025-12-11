package MainTest; // или ваш packageName, напр. formTest

import browser.Browser;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import pages.BasePage;

public class WebFormTest {

    private WebDriver driver;
    private BasePage basePage;

    // Данные для заполнения
    private static final String FULL_NAME = "Волобуева Людмила Михайловна";
    private static final String PASSWORD = "mySecurePass123";

    @BeforeTest
    public void beforeTest() {
        driver = Browser.createDriver();
        basePage = new BasePage(driver);
        basePage.openURL("https://www.selenium.dev/selenium/web/web-form.html");
    }

    @Test
    public void step_1_fillForm() {
        basePage.fillTextAndTextareaWithFullName(FULL_NAME);
        basePage.fillPassword(PASSWORD);
        basePage.setBothCheckboxesChecked();

        basePage.selectDefaultRadio();

        basePage.selectOptionTwoInDropdown();
        basePage.enterSeattleInDatalist();

        basePage.clickSubmit();

    }

    @Test
    public void step_2_verifyFields() {
        String actualTextInput = basePage.getValue(basePage.textInputLocator);
        String actualTextarea = basePage.getTextareaText();
        String actualPassword = basePage.getValue(basePage.passwordInputLocator);
        String selectedDropdownOption = basePage.getSelectedOptionFromDropdown();
        String datalistValue = basePage.getDatalistInputValue();

        boolean checkedCheckboxState = basePage.isCheckboxChecked(basePage.checkedCheckboxLocator);
        boolean defaultCheckboxState = basePage.isCheckboxChecked(basePage.defaultCheckboxLocator);
        boolean defaultRadioSelected = basePage.isDefaultRadioSelected();

        String submitResultMessage = basePage.getResultMessageText();

    }

    @AfterTest
    public void afterTest() {
        if (driver != null) {
            //driver.quit();
        }
    }
}
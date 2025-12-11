package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class BasePage {
    protected WebDriver driver;


    // ТЕКСТОВЫЕ ПОЛЯ
    public By textInputLocator = By.name("my-text");
    public By passwordInputLocator = By.name("my-password");
    public By textareaLocator = By.name("my-textarea");

    public BasePage(WebDriver driver) {
        this.driver = driver;
    }

    public void openURL(String url) {
        driver.get(url);
    }

    // Универсальный метод ввода текста
    public void type(By locator, String text) {
        driver.findElement(locator).sendKeys(text);
    }

    public String getValue(By locator) {
        return driver.findElement(locator).getAttribute("value");
    }

    public String getTextareaText() {
        return driver.findElement(textareaLocator).getText();
    }

    public void fillTextAndTextareaWithFullName(String fullName) {
        type(textInputLocator, fullName);
        type(textareaLocator, fullName);
    }

    public void fillPassword(String password) {
        type(passwordInputLocator, password);
    }

    // Проверка, что значения в полях совпадают с ожидаемыми
    public boolean verifyFieldsContain(String expectedFullName, String expectedPassword) {
        String textInputValue = getValue(textInputLocator);
        String textareaValue = getTextareaText();
        String passwordValue = getValue(passwordInputLocator);

        return expectedFullName.equals(textInputValue) &&
                expectedFullName.equals(textareaValue) &&
                expectedPassword.equals(passwordValue);
    }
    //---------

    //ЧЕКБОКСЫ
    public By checkedCheckboxLocator = By.id("my-check-1");   // "Checked checkbox"
    public By defaultCheckboxLocator = By.id("my-check-2");   // "Default checkbox"

    public void setCheckboxToChecked(By locator) {
        WebElement checkbox = driver.findElement(locator);
        if (!checkbox.isSelected()) {
            checkbox.click();
        }
    }

    public boolean isCheckboxChecked(By locator) {
        return driver.findElement(locator).isSelected();
    }

    public void setBothCheckboxesChecked() {
        setCheckboxToChecked(checkedCheckboxLocator);
        setCheckboxToChecked(defaultCheckboxLocator);
    }

    public boolean areBothCheckboxesChecked() {
        return isCheckboxChecked(checkedCheckboxLocator) &&
                isCheckboxChecked(defaultCheckboxLocator);
    }
    //--------

    //Радиокнопки
    public By checkedRadioLocator = By.id("my-radio-1");   // "Checked radio" (по умолчанию выбран)
    public By defaultRadioLocator = By.id("my-radio-2");   // "Default radio" (не выбран по умолчанию)

    public void selectRadioButton(By radioLocator) {
        WebElement radio = driver.findElement(radioLocator);
        if (!radio.isSelected()) {
            radio.click();
        }
    }

    public boolean isRadioButtonSelected(By radioLocator) {
        return driver.findElement(radioLocator).isSelected();
    }

    public void selectDefaultRadio() {
        selectRadioButton(defaultRadioLocator);
    }

    public boolean isDefaultRadioSelected() {
        return isRadioButtonSelected(defaultRadioLocator);
    }

    //Выпадающие списки
    public By dropdownSelectLocator = By.name("my-select");
    public By datalistInputLocator = By.name("my-datalist");

    public void selectOptionTwoInDropdown() {
        WebElement dropdown = driver.findElement(dropdownSelectLocator);
        Select select = new Select(dropdown);
        select.selectByVisibleText("Two"); // текст из HTML: <option>Two</option>
    }

    public void enterSeattleInDatalist() {
        type(datalistInputLocator, "Seattle");
    }
    public String getSelectedOptionFromDropdown() {
        WebElement dropdown = driver.findElement(dropdownSelectLocator);
        Select select = new Select(dropdown);
        return select.getFirstSelectedOption().getText();
    }


    public String getDatalistInputValue() {
        return getValue(datalistInputLocator);
    }

    //Кнопка
    public By submitButtonLocator = By.tagName("button"); // на странице только одна кнопка
    public By resultMessageLocator = By.id("message");

    public void clickSubmit() {
        driver.findElement(submitButtonLocator).click();
    }

    public String getResultMessageText() {
        return driver.findElement(resultMessageLocator).getText();
    }


}
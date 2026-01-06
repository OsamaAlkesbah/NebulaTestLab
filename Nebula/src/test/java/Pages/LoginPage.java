package Pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import java.util.Objects;

public class LoginPage {

    WebDriver driver;

    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    By usernameField = By.id("username-input");
    By passwordField = By.id("password-input");
    By loginButton = By.id("btn-login");
    By errorMessage = By.id("login-error");
    By togglePasswordBtn = By.id("btn-toggle-password");
    By title = By.xpath("//h1[text()='Nebula TestLab']");
    By description = By.xpath("//p[text()='Please login to start practicing automation scenarios']");
    By logoutButton = By.id("btn-logout");

    // Methods
    public void enterUsername(String username) {
        driver.findElement(usernameField).clear();
        driver.findElement(usernameField).sendKeys(username);
    }



    public void enterPassword(String password) {
        driver.findElement(passwordField).clear();
        driver.findElement(passwordField).sendKeys(password);
    }

    public void clickLogin() {
        driver.findElement(loginButton).click();
    }



    public String getErrorMessage() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        return Objects.requireNonNull(wait
                        .until(ExpectedConditions.visibilityOfElementLocated(errorMessage)))
                .getText()
                .trim();

    }

    public void togglePasswordVisibility() {
        driver.findElement(togglePasswordBtn).click();}

    public String getPasswordFieldType() {
        return driver.findElement(passwordField).getAttribute("type");
    }
    public String getTitleText() {
        return driver.findElement(title).getText().trim();
    }

    public String getDescriptionText() {
        return driver.findElement(description).getText().trim();
    }


    public void loginAsUser(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }
    public boolean isLogoutButtonVisible() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(logoutButton))
                .isDisplayed();
    }

}

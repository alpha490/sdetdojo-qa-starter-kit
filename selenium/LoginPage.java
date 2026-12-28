import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Plain By-locator Page Object Model (avoids brittle PageFactory proxies & Thread.sleep).
 * Companion guide: https://sdetdojo.in/learn?cat=s-tool-selenium
 */
public class LoginPage {
  private final WebDriver driver;
  private final WebDriverWait wait;

  private final By email = By.id("email");
  private final By password = By.id("password");
  private final By submit = By.cssSelector("button[type='submit']");

  public LoginPage(WebDriver driver) {
    this.driver = driver;
    this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
  }

  public void signIn(String user, String pass) {
    wait.until(ExpectedConditions.visibilityOfElementLocated(email)).sendKeys(user);
    driver.findElement(password).sendKeys(pass);
    wait.until(ExpectedConditions.elementToBeClickable(submit)).click();
  }
}

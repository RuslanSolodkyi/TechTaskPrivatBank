import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import java.time.Duration;


public class ChannelPage extends BasePage {

    private String subscribeButton = "//div[@class='ytFlexibleActionsViewModelAction']";
    private String signInButton = "//yt-button-shape[contains(@class, 'ytd-popup-container')]";
    private String notNowButton = "//yt-button-renderer[@id='dismiss-button']";

    public ChannelPage(WebDriver driver) {
        super(driver);
    }

    public ChannelPage clickOnSubscribeButton() {
        if (isElementPresent(By.xpath(notNowButton), 3)) {
            clickOnVisibilityOfElementLocatedByXpath(notNowButton);
        }
        clickOnVisibilityOfElementLocatedByXpath(subscribeButton);
        return this;
    }

    private boolean isElementPresent(By locator, int timeoutInSeconds) {
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
            return shortWait.until(ExpectedConditions.visibilityOfElementLocated(locator)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public ChannelPage assertSignInVisible() {
        try {
            boolean visible = wait.until(ExpectedConditions
                            .visibilityOfElementLocated(By.xpath(signInButton)))
                    .isDisplayed();
            Assert.assertTrue(visible, "Очікується, що кнопка 'Увійти' відображається");
        } catch (TimeoutException e) {
            Assert.fail("Кнопка 'Увійти' не зʼявилась протягом часу очікування");
        }
        return this;
    }
}

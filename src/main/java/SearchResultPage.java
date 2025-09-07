import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.util.List;

public class SearchResultPage extends BasePage {

    public SearchResultPage(WebDriver driver) {
        super(driver);
    }

    public SearchResultPage clickOnVideoByIndex() {
        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(By.xpath("//div[@id='dismissible']/ytd-thumbnail"), 5));
        List<WebElement> videos = wait.until(d -> {
            List<WebElement> list = d.findElements(
                    By.xpath("//ytd-item-section-renderer//ytd-video-renderer[.//ytd-thumbnail-overlay-time-status-renderer//span[contains(normalize-space(.), ':')]]//a[@id='video-title']")
            );
            return list.size() >= 4 ? list : null;
        });

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'})", videos.get(3)
        );
        videos.get(3).click();
        return this;
    }
}
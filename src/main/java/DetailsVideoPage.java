import org.openqa.selenium.WebDriver;


public class DetailsVideoPage extends BasePage {

    public DetailsVideoPage(WebDriver driver) {
        super(driver);
    }

    private String channelAvatar = "//div[@id='owner']//yt-img-shadow[@id='avatar']";

    public DetailsVideoPage clickOnChannelAvatar() {
        clickOnVisibilityOfElementLocatedByXpath(channelAvatar);
        return this;
    }
}

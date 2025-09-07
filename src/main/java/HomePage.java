import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;


public class HomePage extends BasePage {

    public HomePage(WebDriver driver) {
        super(driver);
    }

    private String inputSearchField = "//input[@name='search_query']";
    private String suggestionsDropDownMenu = "//div[contains(@class, 'ytSuggestionComponentSuggestion')]";

    public WebElement searchInputField() {
        return visibilityOfElementLocatedByXpath(inputSearchField);
    }

    public HomePage enterSearchQuery(String query) {
        searchInputField().sendKeys(query);
        return this;
    }

    public HomePage clickSuggestionFieldInDropDownMenuByIndex(int indexSuggestions) {
        clickOnElementByIndex(suggestionsDropDownMenu, indexSuggestions);
        return this;
    }

}

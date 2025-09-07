import org.testng.annotations.Test;


public class YouTubeSubscribeFlowTest extends BaseTest {

    @Test
    public void verifySubscribeRequiresLoginOnYouTubeSearchFlow()  {

        int fourSymbols = 4;
        int secondSuggestionField = 1;

        new BasePage(driver)
                .getPageTitle();

        new HomePage(driver)
                .enterSearchQuery(DataFactory.generateRandomNumbers(fourSymbols))
                .clickSuggestionFieldInDropDownMenuByIndex(secondSuggestionField);

        new SearchResultPage(driver)
                .clickOnVideoByIndex();

        new DetailsVideoPage(driver)
                .clickOnChannelAvatar();

        new ChannelPage(driver)
                .clickOnSubscribeButton()
                .assertSignInVisible();
    }
}

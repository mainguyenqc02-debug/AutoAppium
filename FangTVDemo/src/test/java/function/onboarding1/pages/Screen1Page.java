package function.onboarding1.pages;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import static function.onboarding.utils.TextConstants.*;


public class Screen1Page {
    private AppiumDriver driver;

    @FindBy(xpath = ONBOARDING_IMAGE_XPATH)
    private WebElement onboardingImage;

    @FindBy(xpath = HEADER_SCREEN1_XPATH)
    private WebElement headerText;

    @FindBy(xpath = DESCRIPTION_SCREEN1_XPATH)
    private WebElement descriptionText;

    @FindBy(xpath = CONTINUE_BUTTON_XPATH)
    private WebElement continueButton;

    public Screen1Page(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public boolean isOnboardingImageDisplayed() {
        return onboardingImage.isDisplayed();
    }

    public boolean isHeaderDisplayed() {
        return headerText.isDisplayed();
    }

    public boolean isDescriptionDisplayed() {
        return descriptionText.isDisplayed();
    }

    public void clickContinueButton() {
        continueButton.click();
    }
}

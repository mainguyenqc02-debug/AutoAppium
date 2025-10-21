package function.onboarding.pages;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.slf4j.Logger;

import static function.onboarding.common.TextConstants.*;

public class Screen2Page {
    private AppiumDriver driver;

    @FindBy(xpath = ONBOARDING_IMAGE_XPATH)
    private WebElement onboardingImage;

    @FindBy(xpath = HEADER_SCREEN2_XPATH)
    private WebElement headerText;

    @FindBy(xpath = DESCRIPTION_SCREEN2_XPATH)
    private WebElement descriptionText;

    @FindBy(xpath = CONTINUE_BUTTON_XPATH)
    private WebElement continueButton;

    public Screen2Page(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public boolean isOnboardingImageDisplayed() {
        boolean isDisplayed = onboardingImage.isDisplayed();
        return isDisplayed;
    }

    public boolean isHeaderDisplayed() {
        boolean isDisplayed = headerText.isDisplayed();
        return isDisplayed;
    }

    public boolean isDescriptionDisplayed() {
        boolean isDisplayed = descriptionText.isDisplayed();
        return isDisplayed;
    }

    public void clickContinueButton() {
        continueButton.click();
    }
}

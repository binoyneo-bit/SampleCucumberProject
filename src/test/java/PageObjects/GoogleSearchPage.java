package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class GoogleSearchPage {

    public GoogleSearchPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    @FindBy(how = How.XPATH, using = "//textarea[@title=\"Search\"]")
    private WebElement tgoogleSearch_TextField;

    @FindBy(how = How.XPATH, using = "//input[@value=\"Google Search\"][1]")
    private WebElement tgoogleSearch_Button;


    public void enter_Name(String name) {

        tgoogleSearch_TextField.sendKeys(name);
    }

    public void displaye_Button() {

        tgoogleSearch_Button.isDisplayed();
    }




	}

package stepdefinitions;

import PageObjects.GoogleSearchPage;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GoogleSteps {
    WebDriver driver;

    @Before
    public  void setup(){
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\binoy\\Downloads\\SeleniumProjects\\" +
                "SampleCucumberProject\\src\\test\\resources\\executables\\chromedriver.exe");
        driver=new ChromeDriver();


    }

    @Given("user navigates to {string}")
    public void userNavigatesTo(String url) {
        driver.get(url);
        driver.manage().window().maximize();
    }

    @When("searches for text {string}")
    public void searchesForText(String searchext) {
        GoogleSearchPage home = new GoogleSearchPage(driver);
        home.enter_Name(searchext);
    }


    @Then("user is displayed with google search button")
    public void userIsDisplayedWithGoogleSearchButton() {
        GoogleSearchPage home = new GoogleSearchPage(driver);
        home.displaye_Button();
    }
}

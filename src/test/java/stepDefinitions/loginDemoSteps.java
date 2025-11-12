package stepDefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.AboutBtn;
import pages.logOutnBtn;
import pages.loginPage;
import utils.ReaderFile;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

public class loginDemoSteps {
    WebDriver driver;
    loginPage login;
    AboutBtn about;
    logOutnBtn logout;

    @Given("browser is open")
    public void browser_is_open() {
        driver = new ChromeDriver();
    }
    @And("user is on login page")
    public void user_is_on_login_page() {
        driver.get("https://www.saucedemo.com/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }
    @When("user enters credentials from Excel")
    public void user_enters_credentials_from_excel() throws IOException {
        List<String[]> data = ReaderFile.getLoinData();

        for (String[] cred : data) {
            String username = cred[0];
            String password = cred[1];

            login = new loginPage(driver);
            System.out.println("Trying login with: " + username + " / " + password);

            login.login_Username(username);
            login.login_Password(password);

            driver.navigate().back();
            driver.get("https://www.saucedemo.com/");
            login = new loginPage(driver);
            System.out.println("Trying login with: " + username + " / " + password);

            login.login_Username(username);
            login.login_Password(password);
        }

    }
    @And("And user click on login")
    public void and_user_click_on_login() {
        login.click_login();
    }

    @Then("user is navigated to the About button")
    public void user_is_navigated_to_the_about_button() {
        about =new AboutBtn(driver);
        about.aboutbtn();
    }

    @Then("user is navigated to the logout button")
    public void user_is_navigated_to_the_logout_button() {
        logout=new logOutnBtn(driver);
        logout.clickLogOutBtn();
        driver.close();
    }

}

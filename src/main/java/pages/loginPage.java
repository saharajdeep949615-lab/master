package pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class loginPage {

    WebDriver driver;

    public loginPage(WebDriver driver){
        this.driver=driver;
    }

    By txt_username = By.xpath("//*[@id='user-name']");
    By txt_password = By.xpath("//*[@id='password']");
    By btn_login = By.xpath("//*[@id='login-button']");

    public void login_Username(String username){
        driver.findElement(txt_username).sendKeys(username);
    }
    public void login_Password(String password){
        driver.findElement(txt_password).sendKeys(password);
    }
    public void click_login(){
        driver.findElement(btn_login).click();
    }

}

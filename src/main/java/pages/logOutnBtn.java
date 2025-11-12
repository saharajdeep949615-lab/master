package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class logOutnBtn {

    WebDriver driver;
    commonBTN common;

    public logOutnBtn(WebDriver driver){
        this.driver=driver;
        common=new commonBTN(driver);
    }

    By logOutBtn= By.xpath("//*[@id='logout_sidebar_link']");

    public void clickLogOutBtn(){
        common.clickMiddleBtn();
        driver.findElement(logOutBtn).isDisplayed();
    }

}

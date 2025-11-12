package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AboutBtn {

    WebDriver driver;
    commonBTN common1;

    public AboutBtn(WebDriver driver){
        this.driver=driver;
        common1=new commonBTN(driver);
    }

    By aboutBtn=By.xpath("//*[@id='about_sidebar_link']");

    public void aboutbtn(){
        common1.clickMiddleBtn();
        driver.findElement(aboutBtn).isDisplayed();
    }

}

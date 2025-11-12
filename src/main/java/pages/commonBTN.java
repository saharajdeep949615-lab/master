package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class commonBTN {
    WebDriver driver;
    By text_middle_btn= By.xpath("//*[@id='react-burger-menu-btn']");

    public commonBTN(WebDriver driver){
        this.driver=driver;
    }

    public void clickMiddleBtn(){
        driver.findElement(text_middle_btn).click();
    }
}

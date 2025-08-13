package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;


public class searchPage {
    WebDriver driver;
    By searchBox= By.name("q");

    public searchPage(WebDriver driver){
        this.driver=driver;
    }
    public void enter_anyKeyword(String keyword){
        driver.findElement(searchBox).sendKeys(keyword);
        driver.findElement(searchBox).sendKeys(Keys.ENTER);
    }
    public void remove_keyword(){
        driver.findElement(searchBox).clear();
    }
    public void enter_another_keyword(String keyword){
        driver.findElement(searchBox).sendKeys(keyword);
        driver.findElement(searchBox).sendKeys(Keys.ENTER);
    }

}

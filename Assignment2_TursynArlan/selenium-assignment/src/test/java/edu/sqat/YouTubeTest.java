package edu.sqat;

import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class YouTubeTest {
    public WebDriver driver;
    
    @BeforeEach
    public void setUp(){
        driver = new FirefoxDriver();
        driver.get("https://www.youtube.com/");

    }

    @AfterEach
    void tearDown() {
        if (driver != null) driver.quit();
    }

    @Test
    public void searchTest(){
  
        WebElement element = driver.findElement(By.name("search_query"));
        element.sendKeys("Selenium tutorial");
        element.sendKeys(Keys.ENTER);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        wait.until(ExpectedConditions.urlContains("search_query"));

        List<WebElement> titles = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector("ytd-video-renderer #video-title")));

        Assertions.assertFalse(titles.isEmpty(), "Результатов нет");

    }

    @Test
    public void openVideoTest() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(By.name("search_query")));
        element.sendKeys("Selenium tutorial");
        element.sendKeys(Keys.ENTER);

        wait.until(ExpectedConditions.urlContains("search_query"));

        List<WebElement> titles = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector("ytd-video-renderer #video-title")));
        titles.get(0).click();

        wait.until(ExpectedConditions.urlContains("/watch"));
        WebElement videoTitle = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//ytd-watch-metadata//h1")));

        Assertions.assertFalse(videoTitle.getText().isEmpty(), "Название видео пустое");

        Assertions.assertTrue(driver.getCurrentUrl().contains("/watch"), "Видео не открылось");
    }

    @Test
    public void navigationTest() throws InterruptedException {
          WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(By.name("search_query")));
        element.sendKeys("Selenium tutorial");
        element.sendKeys(Keys.ENTER);

        wait.until(ExpectedConditions.urlContains("search_query"));

        List<WebElement> titles = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector("ytd-video-renderer #video-title")));
        titles.get(0).click();


       wait.until(ExpectedConditions.urlContains("/watch"));
       
       WebElement logo = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//ytd-masthead//a[@id='logo']")));
        logo.click();

        wait.until(ExpectedConditions.urlToBe("https://www.youtube.com/"));

        Assertions.assertEquals("https://www.youtube.com/", driver.getCurrentUrl(),
                "Main page did not opened");
        Thread.sleep(5000); 
        
    }

    @Test
    public void emptySearchTest() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        WebElement element = wait.until(
                ExpectedConditions.elementToBeClickable(By.name("search_query")));

        Thread.sleep(3000); // снимок 1: главная страница до нажатия
        element.sendKeys(Keys.ENTER);
        Thread.sleep(5000); // снимок 2: после Enter с пустым полем

        Assertions.assertFalse(driver.getCurrentUrl().contains("search_query"),
                "Пустой поиск выполнился");
    }


}

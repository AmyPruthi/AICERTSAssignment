package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;

public class CoursePage {
    WebDriver driver;

    public CoursePage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    By videoMode = By.xpath("//button[.//text()[normalize-space()='Video']]");
    By audioMode = By.xpath("//button[.//text()[normalize-space()='Audio']]");
    By podcastMode = By.xpath("//button[.//text()[normalize-space()='Podcast']]");
    By ebookMode = By.xpath("//button[.//text()[normalize-space()='Ebook']]");
    By modulesList = By.xpath("//div[@class='space-y-2']//span[contains(@class,'text-[#C9A74F]')]");
    By videoContent = By.xpath("//video[contains(@src,'AI+')]");
    By audioContent = By.xpath("//audio");

    // Actions
    public void selectVideoMode() {
        driver.findElement(videoMode).click();
    }

    public void selectAudioMode() {
        driver.findElement(audioMode).click();
    }

    public void selectPodcastMode() {
        driver.findElement(podcastMode).click();
    }

    public void selectEbookMode() {
        driver.findElement(ebookMode).click();
    }

    public List<WebElement> getModules() {
        return driver.findElements(modulesList);
    }

    public boolean isVideoVisible() {
        return driver.findElements(videoContent).size() > 0;
    }

    public boolean isAudioVisible() {
        return driver.findElements(audioContent).size() > 0;
    }
}

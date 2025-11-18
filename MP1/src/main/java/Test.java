import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.interactions.Actions;
import io.github.bonigarcia.wdm.WebDriverManager;

 class GfgSearchAndToggle {
    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.geeksforgeeks.org/");
        Thread.sleep(1000);

        WebElement dsaLink = driver.findElement(By.xpath("//a[text()='DSA']"));
        dsaLink.click();
        Thread.sleep(1000);

        JavascriptExecutor js = (JavascriptExecutor) driver;
        Actions actions = new Actions(driver);

        for (int i = 0; i < 5; i++) {
            js.executeScript("window.scrollBy(0, 600);");
            Thread.sleep(1000);
        }

        WebElement heapGuide = driver.findElement(By.xpath("//span[text()='Heap Guide']"));
        js.executeScript("arguments[0].scrollIntoView(true);", heapGuide);
        Thread.sleep(1000);
        heapGuide.click();
        Thread.sleep(1000);

        WebElement themeToggle = driver.findElement(By.xpath("//button[@aria-label='toggle theme']"));
        js.executeScript("arguments[0].click();", themeToggle);
        Thread.sleep(1000);

        driver.findElement(By.xpath("/html/body/nav/div/div/ul[3]/li[1]/div/button/i")).click();
        Thread.sleep(2000);

        driver.quit();
    }
}

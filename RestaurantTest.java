import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class FoodOrderTest {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            // 1. Open website
            driver.manage().window().maximize();
            driver.get("https://pwiddy.interview.tisostudio.com/");

            // 1. Search for restaurant
            WebElement searchBox = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@class='flex-grow']//input"))
            );
            searchBox.sendKeys("West, Mayer and Wintheiser");
            searchBox.submit();

            WebElement restaurant = wait.until(
                ExpectedConditions.elementToBeClickable(
                    By.xpath("//div[text()='West, Mayer and Wintheiser']")
                )
            );
            
             WebElement restaurantResultCheck = wait.until(
                ExpectedConditions.presenceOfAllElementsLocatedBy(
                    By.xpath("//p[text()='No restaurants found. Try a different search.']")
                )
            );
            
            if(restaurantResultCheck.isDisplyed()){
              System.out.println("No Restaurants Found for that name")
            }
            
            else{
            restaurant.click();

            // 2. Add a few items to the cart
            List<WebElement> addButtons = wait.until(
                ExpectedConditions.presenceOfAllElementsLocatedBy(
                    By.xpath("//button[text()='Add']")
                )
            );

            addButtons.get(0).click();
            addButtons.get(1).click();

            // 3. Fill in the address
            WebElement addressInput = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.id("address-input"))
            );
            addressInput.sendKeys("123 Test Street, Hyderabad");

            // 4. Checkout with payment type Cash
            WebElement checkoutBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("checkout-button"))
            );
            checkoutBtn.click();

            WebElement cashOption = wait.until(
                ExpectedConditions.elementToBeClickable(
                    By.xpath("//label[text()='Cash']")
                )
            );
            cashOption.click();

            WebElement confirmBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("confirm-order"))
            );
            confirmBtn.click();

            System.out.println("Test Completed Successfully");
}
        } catch (Exception e) {
            System.out.println("Test Failed: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}

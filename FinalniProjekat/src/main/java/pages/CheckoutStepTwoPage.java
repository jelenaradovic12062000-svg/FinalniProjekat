package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutStepTwoPage extends BasePage {

    private final By finishBtn = By.id("finish");
    private final By totalPriceLabel = By.className("summary_total_label");

    public CheckoutStepTwoPage(WebDriver driver) {
        super(driver);
    }

    public String getTotalPriceText(){
        return getText(totalPriceLabel);
    }

    public void clickFinish(){
        click(finishBtn);
       }
    }

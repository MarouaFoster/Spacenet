package Pages;

import java.util.List;

import org.junit.Assert;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Helper.Config;

public class SetupGaming {
	
	@FindBy(xpath = "/html/body/main/section/div[4]/div/div[2]/section/section/div[3]/div/div/div[1]/div/div")
	List<WebElement> products;
	
	@FindBy(xpath = "/html/body/main/section/div[2]/div[1]/section/div[1]/div[2]/h1")
	WebElement verifProductPage;
	
	public SetupGaming () {
		PageFactory.initElements(Config.driver, this);
	}
	
	public void clickOnProduct (String productTitle) {
		try {
			for(WebElement prduct:products) {
				if(prduct.getText().contains(productTitle)) {
					Config.attente(10);
					prduct.click();
					Config.attente(10);
				}
			}
		} catch (Exception e) {
			// TODO: handle exception
		}
	}
	
	public void verifProductPage (String productTitle) {
		Assert.assertEquals(productTitle.toLowerCase(), verifProductPage.getText().toLowerCase());
	}
	
}

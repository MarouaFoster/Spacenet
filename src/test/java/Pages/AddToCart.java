package Pages;

import java.util.List;

import org.junit.Assert;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Helper.Config;

public class AddToCart {
	
	@FindBy(xpath = "/html/body/main/section/div[2]/div[1]/section/div[1]/div[2]/div[5]/div[1]/form/div[2]/div[1]/div[2]/button")
	WebElement btnAjouterAuPanier;
	
	@FindBy(xpath = "/html/body/div[15]/div/div/div[2]/div/div[2]/div/div/a")
	WebElement btnPasserAlaCaisse;
	
	@FindBy(xpath = "/html/body/main/section/div[2]/div/section/div/div[1]/div[1]/div[1]/h1")
	WebElement verifPanier;
	
	@FindBy(xpath = "/html/body/main/section/div[2]/div/section/div/div[1]/div[1]/div[2]/ul/li/div/div[2]/div[1]/a")
	List<WebElement> verifproductsPanier;
	
	public AddToCart() {
		PageFactory.initElements(Config.driver, this);
	}
	
	public void clickOnAddToCart (String btnAjouterP) {
		//Assert.assertEquals(btnAjouterP, btnAjouterAuPanier.getText());
		btnAjouterAuPanier.click();
		Config.attente(10);
	}
	
	public void clickOnPasserAlaCaisse(String btnPasserAlaC) {
		btnPasserAlaCaisse.click();
	}
	
	public void verifPanier (String productTitle, String panierTitle) {
		
		Config.attente(10);
		
		try {
			for(WebElement verifProductPanier:verifproductsPanier) {
				if(verifProductPanier.getText().contains(productTitle)) {
					Assert.assertEquals(productTitle, verifProductPanier.getText());
				}
			}
		} catch (Exception e) {
			// TODO: handle exception
		}
		
		Assert.assertEquals(panierTitle.toLowerCase(), verifPanier.getText().toLowerCase());
	}
	

}

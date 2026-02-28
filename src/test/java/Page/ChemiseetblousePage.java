package Page;

import java.util.List;

import org.junit.Assert;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Helper.Config;

public class ChemiseetblousePage {

	@FindBy(xpath="/html/body/div[2]/div/span[3]")
	WebElement barre;
	
@FindBy(xpath="/html/body/div[6]/div[3]/div[4]/main/div/div[4]/div/ul/li/div/div[2]/div[3]/div[1]/h6/a")
List <WebElement> articles;

@FindBy(tagName="h1")
WebElement verifarticle;

public ChemiseetblousePage() {
	PageFactory.initElements(Config.driver, this);
}

public void clickOnMenu(String articlename) {
Config.attente(10);
barre.click();
try {
	for(WebElement article:articles) {
		if(article.getText().contains(articlename)) 
			article.click();
		}
		
			
	}catch (Exception e) {
		// TODO: handle exception
	}
}

public void verifarticle(String articlename) throws InterruptedException  {
Thread.sleep(3000);
	String actual=verifarticle.getText();
	Assert.assertEquals(actual, articlename);
}
}

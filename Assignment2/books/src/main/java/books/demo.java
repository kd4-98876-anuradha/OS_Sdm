package books;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class demo {
	static void delay(int ms) {
		try {
			Thread.sleep(ms);
		} catch (InterruptedException e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}
	
	public static void main(String [] args) {
		String url = "https://nilesh-g.github.io/learn-web/HTML/demo14.html";
		WebDriver driver= new EdgeDriver();
		driver.get(url);
//		delay(2000);
		
		List<WebElement> th = driver.findElements(By.xpath("/html/body/table/thead/tr/th"));
		
		for (WebElement webElement : th) {
			System.out.print(" "+webElement.getText());
		}
		System.out.println();
		
		List<WebElement> tr = driver.findElements(By.xpath("/html/body/table/tbody/tr"));
		for (WebElement webElement : tr) {
			List<WebElement> td = webElement.findElements(By.tagName("td"));
			
			for (WebElement cell : td) {
		        System.out.print(cell.getText() + " | ");
		    }

		    System.out.println();

		}
		
		driver.quit();
		
		
	}
	
	
	
}

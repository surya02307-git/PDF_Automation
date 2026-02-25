package SameTabAnotherTab;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import java.util.Iterator;
import java.util.Set;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class NewTab {

	WebDriver driver;

	@BeforeTest
	public void setup() throws InterruptedException {

		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.hdfc.bank.in/interest-rates");
		Thread.sleep(3000);

	}

	@Test
	public void ReadNewTab() throws InterruptedException, IOException {

		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,700)");
		Thread.sleep(3000);

		driver.findElement(By.xpath("//h4[text()='Accounts']")).click();
		Thread.sleep(2000);
		driver.findElement(By.linkText("Historic Rates")).click();
		Thread.sleep(6000);

		WebElement link = driver.findElement(By.xpath("//a[@title='savings-account-interest-rate']"));
		

		//link.click();
		
		String url = link.getAttribute("href");

		Thread.sleep(6000);

//		Set<String> window = driver.getWindowHandles();
//		Iterator<String> it = window.iterator();
//		String parentWind = it.next();
//		String childWind = it.next();
//		driver.switchTo().window(childWind);
//
//		String url = driver.getCurrentUrl();
//		System.out.println("PDF tab url :" + url);

		URL pdfURL = new URL(url);
		URLConnection urlCon = pdfURL.openConnection();

		InputStream ip = urlCon.getInputStream();

		BufferedInputStream bf = new BufferedInputStream(ip);

		// Total Page
		PDDocument pdDoc = PDDocument.load(bf);
		int pageCount = pdDoc.getNumberOfPages();
		System.out.println("Total Page " + pageCount);
		Assert.assertEquals(pageCount, 1);

		// meta data
		System.out.println("-------------Meta data of PDF--------------");
		System.out.println(pdDoc.getVersion());
		System.out.println(pdDoc.getCurrentAccessPermission().canPrint());
		System.out.println(pdDoc.getCurrentAccessPermission().isReadOnly());
		System.out.println(pdDoc.getCurrentAccessPermission().isOwnerPermission());

		System.out.println(pdDoc.getDocumentInformation().getAuthor());
		System.out.println(pdDoc.getDocumentInformation().getCreator());
		System.out.println(pdDoc.getDocumentInformation().getTitle());
		System.out.println(pdDoc.getDocumentInformation().getCreationDate());

		System.out.println(pdDoc.isEncrypted());
		System.out.println(pdDoc.getDocumentId());

		// Read Full PDF
		PDFTextStripper stripper = new PDFTextStripper();
		String fullText = stripper.getText(pdDoc);
		System.out.println(fullText);
		Assert.assertTrue(fullText.contains("Savings"));

//		stripper.setStartPage(23);
//		String pageText = stripper.getText(pdDoc);
//		System.out.println(pageText);

		pdDoc.close();
		
		//driver.close();
		//driver.switchTo().window(parentWind);
		//System.out.println(driver.getCurrentUrl());

	}

	@AfterTest
	public void tearDown() {
		driver.quit();
	}

}

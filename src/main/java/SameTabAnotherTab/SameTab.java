package SameTabAnotherTab;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class SameTab {

	WebDriver driver;

	@BeforeTest
	public void setup() {

		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.princexml.com/samples/");

	}

	@Test
	public void ReadSameTab() throws InterruptedException, IOException {

		driver.findElement(By.linkText("PDF")).click();
		Thread.sleep(8000);

		String url = driver.getCurrentUrl();

		URL pdfURL = new URL(url);
		URLConnection urlCon = pdfURL.openConnection();
		// urlCon.addRequestProperty("User-Agent", "Mozilla");

		InputStream ip = urlCon.getInputStream();

		BufferedInputStream bf = new BufferedInputStream(ip);

		// Total Page
		PDDocument pdDoc = PDDocument.load(bf);
		int pageCount = pdDoc.getNumberOfPages();
		System.out.println("Total Page " + pageCount);
		Assert.assertEquals(pageCount, 660);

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
//		String fullText = stripper.getText(pdDoc);
//		System.out.println(fullText);
//		Assert.assertTrue(fullText.contains("negative"));

		stripper.setStartPage(23);
		String pageText = stripper.getText(pdDoc);
		System.out.println(pageText);

	}

	@AfterTest
	public void tearDown() {
		driver.quit();
	}
}

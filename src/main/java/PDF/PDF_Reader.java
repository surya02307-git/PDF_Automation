package PDF;

import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class PDF_Reader {

	WebDriver driver;

	//URL link path
	String url = "file:///C:/Users/surya/Downloads/c4611_sample_explain.pdf";
	
	//File Path
	// String url = "https://www.adobe.com/support/products/enterprise/knowledgecenter/media/c4611_sample_explain.pdf";

	@BeforeTest
	public void pdfRead() {

		ChromeOptions options = new ChromeOptions();
		// options.addArguments("--headless");
		options.addArguments("--incognito");

		// driver = new ChromeDriver(options);
		driver = new FirefoxDriver();

		driver.get(url);

	}

	@Test
	public void pdfReaderTest() throws IOException {

		URL pdfUrl = new URL(url);
		InputStream ip = pdfUrl.openStream();
		BufferedInputStream bf = new BufferedInputStream(ip);
		PDDocument pdDoc = PDDocument.load(bf);

		// Page Count
		int pageCount = pdDoc.getNumberOfPages();
		System.out.println("PDF page count " + pageCount);
		Assert.assertEquals(pageCount, 4);

		// Page Content/text
		PDFTextStripper pdfStripper = new PDFTextStripper();
//		String pdfText = pdfStripper.getText(pdDoc);
//		System.out.println(pdfText);
//		Assert.assertTrue(pdfText.contains("PDF BOOKMARK SAMPLE"));
//		Assert.assertTrue(pdfText.contains("Sample Data File "));
//		Assert.assertTrue(pdfText.contains("ap_bookmark.IFD"));
//		Assert.assertTrue(pdfText.contains("Running the Sample "));

		// Set the page number and get the text
		pdfStripper.setStartPage(4);// any specific page
		String pdfText = pdfStripper.getText(pdDoc);
		System.out.println(pdfText);
		Assert.assertTrue(pdfText.contains("Running the Sample "));

	}

	@AfterTest
	public void tearDown() {
		driver.quit();
	}

}

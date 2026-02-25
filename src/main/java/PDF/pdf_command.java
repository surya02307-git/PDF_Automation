package PDF;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class pdf_command {

	WebDriver driver;

	// ✅ Local PDF file path (opened using file:// URL)
	String url = "file:///C:/Users/surya/Downloads/c4611_sample_explain.pdf";

	// ✅ Online PDF URL (you can use this instead of local file)
	// String url =
	// "https://www.adobe.com/support/products/enterprise/knowledgecenter/media/c4611_sample_explain.pdf";

	
	@BeforeTest
	public void pdfRead() {

		// ChromeOptions used to customize browser behavior
		ChromeOptions options = new ChromeOptions();

		// Open browser in incognito/private mode
		options.addArguments("--incognito");

		// If you want headless mode, enable this
		// options.addArguments("--headless");

		// Starting Firefox browser
		// (Chrome is commented because Firefox is used here)
		driver = new FirefoxDriver();

		// Open the PDF in browser
		driver.get(url);
	}

	// ✅ This is your main TEST method
	@Test
	public void pdfReaderTest() throws IOException {

		// Convert String URL to actual URL object
		URL pdfUrl = new URL(url);

		// Open PDF file as InputStream
		InputStream ip = pdfUrl.openStream();

		// BufferedInputStream improves file reading performance
		BufferedInputStream bf = new BufferedInputStream(ip);

		// Load the PDF document into PDFBox
		PDDocument pdDoc = PDDocument.load(bf);

		//  Get total number of pages in the PDF
		int pageCount = pdDoc.getNumberOfPages();
		System.out.println("PDF page count: " + pageCount);

		//  Validate expected page count using TestNG assertion
		Assert.assertEquals(pageCount, 4);

		//  Used to extract text from the PDF
		PDFTextStripper pdfStripper = new PDFTextStripper();

		
		/*
		 * String pdfText = pdfStripper.getText(pdDoc); 
		 * System.out.println(pdfText);
		 * 
		 * Assert.assertTrue(pdfText.contains("PDF BOOKMARK SAMPLE"));
		 * Assert.assertTrue(pdfText.contains("Sample Data File "));
		 * Assert.assertTrue(pdfText.contains("ap_bookmark.IFD"));
		 * Assert.assertTrue(pdfText.contains("Running the Sample "));
		 */

		//  Read only a SPECIFIC page from the PDF (page 4)
		pdfStripper.setStartPage(4);

		// Extract text from only the selected page
		String pdfText = pdfStripper.getText(pdDoc);

		// Print the extracted PDF text
		System.out.println(pdfText);

		//  Validate specific text present in the PDF
		Assert.assertTrue(pdfText.contains("Running the Sample "));
	}

	
	@AfterTest
	public void tearDown() {

		// Close the browser
		driver.quit();
	}

}

package PDF;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class pdf_validate {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

		// ---------- PDF FILE PATH ----------
		// Local file path
		String url = "file:///C:/Users/surya/Downloads/c4611_sample_explain.pdf";

		// ---------- Open Chrome Browser ----------
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--incognito");
		// options.addArguments("--headless"); // Uncomment if you want headless mode

		WebDriver driver = new ChromeDriver(options);

		// Open PDF in browser
		driver.get(url);

		// ---------- READ PDF USING PDFBOX ----------

		// Convert String URL to URL object
		URL pdfUrl = new URL(url);

		// Open PDF as InputStream
		InputStream inputStream = pdfUrl.openStream();

		// Add buffering for fast reading
		BufferedInputStream bufferedStream = new BufferedInputStream(inputStream);

		// Load PDF document
		PDDocument document = PDDocument.load(bufferedStream);

		// ---------- PRINT NUMBER OF PAGES ----------
		int pageCount = document.getNumberOfPages();
		System.out.println("Total Pages in PDF: " + pageCount);

		// ---------- READ TEXT FROM PDF ----------
		PDFTextStripper pdfStripper = new PDFTextStripper();

		// Read only page 4
		pdfStripper.setStartPage(4);
	
		String pdfText = pdfStripper.getText(document);

		System.out.println("\n----- PDF PAGE 4 TEXT -----\n");
		System.out.println(pdfText);

		// ---------- CLOSE PDF ----------
		document.close();

		// ---------- CLOSE BROWSER ----------
		driver.quit();

	}

}

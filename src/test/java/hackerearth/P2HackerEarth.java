package hackerearth;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class P2HackerEarth {

	/* Task 1: Get the title of the webpage.
	 * Steps to implement:
	 * 1. Open the URL: "https://projects.hackerearth.com/p2/index.html".
	 * 2. **WAIT** for the page title to be available using
	 * `ExpectedConditions.titleContains()`.
	 * 3. Retrieve the page title using `driver.getTitle()`.
	 * 4. Return the page title.
	 *
	 * @param driver WebDriver instance
	 * @return Page title as a String
	 */
public String getTitle(WebDriver driver)throws InterruptedException
{
	driver.get("https://projects.hackerearth.com/p2/index.html");
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
	wait.until(ExpectedConditions.titleContains("Blog - HE"));
	String title=driver.getTitle();
	
	
	
	return title;
	
}

/*
 * Task 2: Retrieve profile details.
 * Steps to implement:
 * 1. **WAIT** for the Profile link to be **CLICKABLE** and navigate.
 * 2. **WAIT** for the View Details link to be **CLICKABLE** and navigate.
 * 3. **WAIT** to retrieve current URL, Name, and Email using
 * `ExpectedConditions.visibilityOfElementLocated()`.
 * 4. Return details as a list of strings [URL, Name, Email].
 *
 * @param driver WebDriver instance
 * @return List of profile details [URL, Name, Email]
 */
public List<String>profileDetails(WebDriver driver)throws InterruptedException
{
	driver.get("https://projects.hackerearth.com/p2/index.html");
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
	WebElement profileLink=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@href='#/profile']")));
	profileLink.click();
	WebElement viewDetailsLink=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@href='#/profile/details']")));
	viewDetailsLink.click();
	
	String currentURL=driver.getCurrentUrl();
	
	WebElement nameElement=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[span[text()='Name:']]")));
	WebElement emailElement=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[span[text()='Email:']]")));
	
	String name=nameElement.getText();
	String email=emailElement.getText();
	
	List<String>details=new ArrayList<>();
	details.add(currentURL);
	details.add(name);
	details.add(email);

	return details;
	
}
	
/*
 * Task 3: Edit profile details.
 * Steps to implement:
 * 1. **WAIT** for the "Edit Profile" link to be clickable and navigate to the
 * Edit Profile section.
 * 2. **WAIT** to update Name and Email fields.
 * 3. Update the Name field to "Scot Lee".
 * 4. Update the Email field to "scot.lee@example.com".
 * 5. **WAIT** to click Save and navigate back.
 * 6. Save the updated details by clicking the "Save" button.
 * 7. Navigate back to the "View Details" section.
 * 8. **WAIT** to retrieve updated Name and Email.
 * 9. Return updated details as a list of strings [Name, Email]
 *
 * @param driver WebDriver instance
 * @return List of updated profile details [Name, Email]
 */

public List<String>editProfile(WebDriver driver)throws InterruptedException{
	
	driver.get("https://projects.hackerearth.com/p2/index.html");
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
	WebElement profileLink=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@href='#/profile']")));
	profileLink.click();
	WebElement editProfile=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@href='#/profile/edit']")));
	editProfile.click();
	WebElement updatedname=wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("name")));
	WebElement updateemail=wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("email")));
	updatedname.clear();
	updatedname.sendKeys("Tester");
	updateemail.clear();
	updateemail.sendKeys("Test@gmai.com");
	
	WebElement saveChanges=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Save Changes']")));
	saveChanges.click();
	driver.navigate().back();
	
	WebElement viewDetails=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='View Details']")));
	viewDetails.click();
	
	WebElement updatedName=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[span[text()='Name:']]")));
	WebElement udatedEmail=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[span[text()='Email:']]")));
	
	String upname=updatedName.getText();
	String upemail=udatedEmail.getText();
	
	List<String>updatedDetails=new ArrayList<>();
	updatedDetails.add(upname);
	updatedDetails.add(upemail);
	
	return updatedDetails;
}

/* Task 4: Retrieve About section details.
* Steps to implement:
* 1. **WAIT** for the About link to be **CLICKABLE** using
* `ExpectedConditions.elementToBeClickable()`.
* 2. Retrieve the current URL of the About page.
* 3. Retrieve the content text displayed on the About page using
* `ExpectedConditions.visibilityOfElementLocated()`.
* 4. Return details as a list of strings [URL, Text].
*
* @param driver WebDriver instance
* @return List of About section details [URL, Text]
*/
public List<String>aboutSection(WebDriver driver)throws InterruptedException
{
	driver.get("https://projects.hackerearth.com/p2/index.html");
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
	WebElement aboutLink=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@href='#/about']")));
	aboutLink.click();
	String currentURL=driver.getCurrentUrl();
	
	WebElement content=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[@class='sc-kdtqzl kVuczX']")));
	String about=content.getText();
	
	List<String>about1=new ArrayList<>();
	about1.add(currentURL);
	about1.add(about);
	
	
	return about1;
	
	
}
	
	public static void main(String[] args) throws InterruptedException
	{
		// TODO Auto-generated method stub
WebDriver driver=new ChromeDriver();
driver.manage().window().maximize();
P2HackerEarth obj=new P2HackerEarth();
//System.out.println("Task1:"+obj.getTitle(driver));
//System.out.println("task2:"+obj.profileDetails(driver));
//System.out.println("Task3:"+obj.editProfile(driver));
System.out.println("Task3:"+obj.aboutSection(driver));


driver.quit();

	}

}

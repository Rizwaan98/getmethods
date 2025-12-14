	package selenium1;
	
	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
	
	public class getmethods {
	
		public static void main(String[] args) {
			// TODO Auto-generated method stub
	    
	        WebDriver driver = new ChromeDriver();
	        //WebDriver get Methods
	       // 1. get(String url) Opens a web page.
	        driver.get("https://www.amazon.in/");
	        //2. getTitle() Returns the title of the current page.
	        System.out.println("Title: "+driver.getTitle());
	        //3. getCurrentUrl() Returns the current page URL.
	        System.out.println("current page URL: "+driver.getCurrentUrl());
	        //4. getPageSource() Returns the HTML source code of the page.
	        //System.out.println("pageSource: "+driver.getPageSource());
	        //5.getWindowHandle() Returns the ID of the current browser window.
	        System.out.println("ID: "+driver.getWindowHandle());
	        driver.findElement(By.xpath("//*[@id=\"nav-xshop\"]/ul/li[6]/div/a")).click();
	       // 6. getWindowHandles() Returns IDs of all open browser windows.
	        System.out.println("multiple ID: "+driver.getWindowHandles());
	        //Closes all open browser windows/tabs
	        driver.quit();
	        
	        
		}
	
	}

package week1.day2;

public class Browser {
	
	 public void LaunchBrowser(String BrowserName)
	{
	System.out.println(BrowserName);
	}
	
	 String loadUrl()
	 {
		 return "Url loaded successfully";
		 
	 }
public static void main(String[] args) {
	Browser c1 =new Browser();
	c1.LaunchBrowser("chrome");
	System.out.println(c1.loadUrl());
	
}
}


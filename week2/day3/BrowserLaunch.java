package week2.day3;


public class BrowserLaunch {

	public static void launchBrowser(String browsername) {
		System.out.println(browsername + "Browser Launched");
	}

	public void loadURL() {
		System.out.println("www.google.com");
	}

	public static void main(String args[]) {
		BrowserLaunch browser = new BrowserLaunch();
		browser.launchBrowser("Chrome");
		browser.loadURL();
		
		//Launching Edge Browser From another Class
		EdgeClass edgebrowser = new EdgeClass();
		edgebrowser.Edge();
		
	}
}

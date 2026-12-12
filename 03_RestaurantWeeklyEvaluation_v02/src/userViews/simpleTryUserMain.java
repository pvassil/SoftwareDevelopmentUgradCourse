package userViews;



import mainEngine.IMainEngine;
import mainEngine.MainEngineFactory;

public final class simpleTryUserMain {

	public static void main(String[] args) {
		
		MainEngineFactory mainEngineFactory = new MainEngineFactory();
		IMainEngine mainEngine  = mainEngineFactory.createMainEngine();
		
		int _loadFlag;
		_loadFlag = mainEngine.loadAllData();
		mainEngine.computeAllStats();
		System.out.println("Loading returned: " + _loadFlag + "\n");
	
		mainEngine.createReports("ReportGeneratorForFiles");
		mainEngine.createReports("ReportGeneratorForHTML");
		

	}
}

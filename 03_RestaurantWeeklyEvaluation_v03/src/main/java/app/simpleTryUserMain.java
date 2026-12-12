package app;

import java.io.IOException;

import controller.IMainController;
import controller.MainControllerFactory;



public final class simpleTryUserMain {

	public static void main(String[] args) {
		
		try {
			System.err.println("#### " + new java.io.File(".").getCanonicalPath() );
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		MainControllerFactory mainEngineFactory = new MainControllerFactory();
		IMainController mainEngine  = mainEngineFactory.createMainController();
		mainEngine.performRestaurantAssessment();
	}
}

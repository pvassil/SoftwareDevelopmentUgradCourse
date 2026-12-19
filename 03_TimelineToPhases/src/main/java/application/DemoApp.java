package application;

import java.io.FileNotFoundException;
import java.io.PrintStream;

import engine.EngineFactory;
import engine.IEngine;

final class DemoApp {
	public static void main(String[] args) throws FileNotFoundException {
		EngineFactory factory = new EngineFactory();
		IEngine engine = factory.createMainEngine();

		if (engine.setTimeSeries("src/test/resources/input/demoTimeLine.txt") <= 0) {
			return;
		}
		engine.producePhases();

		engine.setVisualizer("ConsoleVisualizer");
		try (PrintStream text = new PrintStream("src/test/resources/output/demoTimeLine.txt")) {
			engine.visualize(text);
			for (String phase : engine.reportPhases()) {
				text.println(phase);
			}
		}

		engine.setVisualizer("HtmlVisualizer");
		try (PrintStream html = new PrintStream("src/test/resources/output/demoTimeLine.html")) {
			engine.visualize(html);
		}
	}
}

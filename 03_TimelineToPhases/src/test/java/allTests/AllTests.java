package allTests;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;
import org.junit.runners.Suite.SuiteClasses;

import analysis.AnalyserTest;
import application.DemoAppTest;
import application.InteractiveCLIAppTest;
import domain.PhaseTest;
import domain.TimeSeriesTest;
import domain.ValuePairTest;
import engine.MainEngineTest;
import parsing.ParserTest;
import visual.VisualizerTest;

@RunWith(Suite.class)
@SuiteClasses({
	ValuePairTest.class, TimeSeriesTest.class, PhaseTest.class,
	ParserTest.class, AnalyserTest.class, VisualizerTest.class,
	MainEngineTest.class, DemoAppTest.class, InteractiveCLIAppTest.class
})
public class AllTests {
}

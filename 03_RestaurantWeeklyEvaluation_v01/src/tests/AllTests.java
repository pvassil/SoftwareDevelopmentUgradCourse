package tests;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;
import org.junit.runners.Suite.SuiteClasses;


@RunWith(Suite.class)
@SuiteClasses({ DataModelTest.class, EmployeeTest.class, RecordLoaderTest.class, MainEngineTest.class })
public class AllTests {
	//no need to add sth here. The above directives simply run all tests
}

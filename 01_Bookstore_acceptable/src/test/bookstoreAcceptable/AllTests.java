package bookstoreAcceptable;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;
import org.junit.runners.Suite.SuiteClasses;

@RunWith(Suite.class)
@SuiteClasses({ BookTest.class, CDTest.class, ItemManagerTest.class, ShoppingCartTest.class })
public class AllTests {
	//no need to add sth here. The above directives simply run all tests
}

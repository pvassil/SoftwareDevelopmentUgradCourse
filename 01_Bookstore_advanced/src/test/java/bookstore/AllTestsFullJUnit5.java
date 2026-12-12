package bookstore;

import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

/** Runs the JUnit 5 copies of the bookstore tests. */
@Suite
@SelectClasses({ BookJUnit5Test.class, CDJUnit5Test.class,
        ItemManagerJUnit5Test.class, ShoppingCartJUnit5Test.class })
public class AllTestsFullJUnit5 {
}

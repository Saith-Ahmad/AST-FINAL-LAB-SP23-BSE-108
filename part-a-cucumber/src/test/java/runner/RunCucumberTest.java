package runner;

import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

/**
 * JUnit Platform Suite runner for Cucumber (Task 1A).
 *
 * Running `mvn test` executes this class, which discovers the .feature files
 * on the classpath under "features" and runs them with the Cucumber engine.
 *
 * Glue (step packages), plugins and default tag filters are configured in
 * src/test/resources/junit-platform.properties.
 */
@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features")
public class RunCucumberTest {
}

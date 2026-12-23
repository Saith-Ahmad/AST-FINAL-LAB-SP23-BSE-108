package steps;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

/**
 * Lifecycle hooks (Task 2D).
 *
 * The shared {@link World} is injected by PicoContainer.
 */
public class Hooks {

    private final World world;

    public Hooks(World world) {
        this.world = world;
    }

    /** Create a fresh, empty cart before every scenario. */
    @Before
    public void createFreshCart() {
        world.cart = new shop.Cart();
        world.caughtException = null;
    }

    /** After every step: if the scenario has failed, attach a diagnostic message. */
    @AfterStep
    public void afterEachStep(Scenario scenario) {
        if (scenario.isFailed()) {
            scenario.log("Step failed in scenario: " + scenario.getName());
        }
    }

    /** Clean up after every scenario. */
    @After
    public void cleanUp() {
        world.cart = null;
        world.caughtException = null;
    }
}

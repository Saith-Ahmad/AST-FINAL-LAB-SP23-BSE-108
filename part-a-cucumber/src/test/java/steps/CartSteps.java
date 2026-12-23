package steps;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.ParameterType;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Step definitions for the Shopping Cart feature files.
 *
 * The shared {@link World} is injected by PicoContainer (Task 2G). Business
 * logic stays in {@link shop.Cart}; these steps only drive it and assert.
 */
public class CartSteps {

    private static final double DELTA = 0.001;

    private final World world;

    public CartSteps(World world) {
        this.world = world;
    }

    // --- Custom parameter type (Task 2C): money like "$12.50" -> Double ---
    @ParameterType("\\$([0-9]+(?:\\.[0-9]{1,2})?)")
    public Double money(String amount) {
        return Double.parseDouble(amount);
    }

    /** Run a cart action, remembering any thrown exception for a later Then step. */
    private void attempt(Runnable action) {
        try {
            action.run();
            world.caughtException = null;
        } catch (RuntimeException e) {
            world.caughtException = e;
        }
    }

    // ----------------------------- Given -----------------------------

    @Given("the cart is empty")
    public void theCartIsEmpty() {
        assertTrue(world.cart.isEmpty(), "Expected the cart to start empty");
    }

    // ------------------------------ When ------------------------------

    @When("the customer adds {int} {string}")
    public void theCustomerAdds(int quantity, String item) {
        attempt(() -> world.cart.add(item, quantity));
    }

    @When("the customer adds these items:")
    public void theCustomerAddsTheseItems(DataTable table) {
        List<Map<String, String>> rows = table.asMaps();
        for (Map<String, String> row : rows) {
            String item = row.get("item");
            int quantity = Integer.parseInt(row.get("quantity"));
            attempt(() -> world.cart.add(item, quantity));
        }
    }

    @When("the customer removes {string}")
    public void theCustomerRemoves(String item) {
        attempt(() -> world.cart.remove(item));
    }

    @When("the customer applies the code {string}")
    public void theCustomerAppliesTheCode(String code) {
        // "NONE" means no code is applied (used by the Scenario Outline).
        if (code == null || code.equalsIgnoreCase("NONE") || code.equals("-")) {
            return;
        }
        attempt(() -> world.cart.applyCode(code));
    }

    // ------------------------------ Then ------------------------------

    // Uses the {money} parameter type (Task 2C - step 1 of 2).
    @Then("the subtotal should be {money}")
    public void theSubtotalShouldBe(Double expected) {
        assertEquals(expected, world.cart.subtotal(), DELTA);
    }

    // Uses the {money} parameter type (Task 2C - step 2 of 2).
    @Then("the total should be {money}")
    public void theTotalShouldBe(Double expected) {
        assertEquals(expected, world.cart.total(), DELTA);
    }

    // Uses the built-in {double} Cucumber Expression.
    @Then("the shipping should be {double}")
    public void theShippingShouldBe(double expected) {
        assertEquals(expected, world.cart.shipping(), DELTA);
    }

    @Then("the cart should contain {int} {string}")
    public void theCartShouldContainQuantity(int quantity, String item) {
        assertEquals(quantity, world.cart.quantityOf(item));
    }

    @Then("the cart should not contain {string}")
    public void theCartShouldNotContain(String item) {
        assertFalse(world.cart.contains(item), "Did not expect the cart to contain " + item);
    }

    @Then("the cart should be empty")
    public void theCartShouldBeEmpty() {
        assertTrue(world.cart.isEmpty(), "Expected the cart to be empty");
    }

    @Then("the cart should have {int} item types")
    public void theCartShouldHaveItemTypes(int count) {
        assertEquals(count, world.cart.itemTypeCount());
    }

    // Expected-error check (Task 2G) - asserts the exact message.
    @Then("the action is rejected with {string}")
    public void theActionIsRejectedWith(String expectedMessage) {
        assertNotNull(world.caughtException, "Expected an error but none was thrown");
        assertEquals(expectedMessage, world.caughtException.getMessage());
    }
}

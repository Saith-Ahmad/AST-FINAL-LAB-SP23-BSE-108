/// <reference types="cypress" />

// =============================================================
// Task 1 - Form Test (the 6th required functional test)
// Site under test: https://www.saucedemo.com
// Fills the checkout form and asserts the order confirmation.
// =============================================================

describe("Task 1 - Checkout form", () => {
  beforeEach(() => {
    cy.loginAsStandardUser();
  });

  // Form Test 1: fill a form, submit, assert a confirmation message
  it("Form Test 1: completes the checkout form and shows a confirmation", () => {
    // Add an item to the cart.
    cy.get('[data-test="add-to-cart-sauce-labs-backpack"]').click();

    // Go to the cart and start checkout.
    cy.get(".shopping_cart_link").click();
    cy.get('[data-test="checkout"]').click();

    // Fill out the checkout information form.
    cy.get("#first-name").type("Ahmad");
    cy.get("#last-name").type("Khan");
    cy.get("#postal-code").type("54000");
    cy.get('[data-test="continue"]').click();

    // Finish the order.
    cy.get('[data-test="finish"]').click();

    // Assert the success / confirmation message.
    cy.url().should("include", "/checkout-complete.html");
    cy.get(".complete-header")
      .should("be.visible")
      .and("have.text", "Thank you for your order!");
  });
});

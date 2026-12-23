/// <reference types="cypress" />

// =============================================================
// Task 1 - Navigation Tests (2 of the 6 required functional tests)
// Site under test: https://www.saucedemo.com
// We log in first (via the custom command) because the pages we
// navigate between are behind authentication.
// =============================================================

describe("Task 1 - Navigation", () => {
  beforeEach(() => {
    // Reusable login so each navigation test starts on the products page.
    cy.loginAsStandardUser();
  });

  // Navigation Test 1: click a menu/product link -> correct page + URL match
  it("Navigation Test 1: opens a product detail page and the URL matches", () => {
    // Click a product name link from the inventory list.
    cy.get(".inventory_item_name").first().click();

    // Assert the correct page opened (URL + heading).
    cy.url().should("include", "/inventory-item.html");
    cy.get(".inventory_details_name").should("be.visible");
    cy.get('[data-test="back-to-products"]').should("be.visible");
  });

  // Navigation Test 2: visit 2 different pages in sequence -> each heading correct
  it("Navigation Test 2: visits the cart then back to products in sequence", () => {
    // Page 1: open the shopping cart.
    cy.get(".shopping_cart_link").click();
    cy.url().should("include", "/cart.html");
    cy.get(".title").should("be.visible").and("have.text", "Your Cart");

    // Page 2: continue shopping -> back on the products page.
    cy.get('[data-test="continue-shopping"]').click();
    cy.url().should("include", "/inventory.html");
    cy.get(".title").should("be.visible").and("have.text", "Products");
  });
});

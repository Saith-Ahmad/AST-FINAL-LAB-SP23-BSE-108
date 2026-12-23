/// <reference types="cypress" />

// =============================================================
// Task 2 - Custom Command usage
// Uses the cy.login() custom command defined in
// cypress/support/commands.js instead of repeating the
// username / password / submit steps in each test.
// =============================================================

describe("Task 2 - Custom command (login)", () => {
  it("logs in using the custom cy.login command (valid user)", () => {
    // One line replaces visit + type username + type password + click.
    cy.login("standard_user", "secret_sauce");

    cy.url().should("include", "/inventory.html");
    cy.get(".title").should("have.text", "Products");
  });

  it("reuses the custom command to confirm a locked-out user is blocked", () => {
    cy.login("locked_out_user", "secret_sauce");

    // Locked user stays on the login page with an error.
    cy.get('[data-test="error"]')
      .should("be.visible")
      .and("contain.text", "locked out");
    cy.url().should("not.include", "/inventory.html");
  });
});

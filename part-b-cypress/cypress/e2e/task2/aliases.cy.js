/// <reference types="cypress" />

// =============================================================
// Task 2 - Alias Practice
// Save an element with .as('alias') and reuse it later in the
// same test with cy.get('@alias').
// =============================================================

describe("Task 2 - Aliases", () => {
  beforeEach(() => {
    cy.visit("/");
  });

  it("saves the login button as an alias and reuses it", () => {
    // Save the username field as an alias.
    cy.get("#user-name").as("usernameField");

    // Use the alias to type into it.
    cy.get("@usernameField").type("standard_user");

    // Use the alias again later in the same test to assert its value.
    cy.get("@usernameField").should("have.value", "standard_user");

    // A second alias for the login button, reused to click it.
    cy.get("#login-button").as("loginBtn");
    cy.get("#password").type("secret_sauce");
    cy.get("@loginBtn").click();

    cy.url().should("include", "/inventory.html");
  });
});

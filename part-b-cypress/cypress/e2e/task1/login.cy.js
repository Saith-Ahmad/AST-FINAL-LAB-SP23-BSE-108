/// <reference types="cypress" />

// =============================================================
// Task 1 - Login Tests (3 of the 6 required functional tests)
// Site under test: https://www.saucedemo.com
// Every test uses cy.visit(), cy.get() and cy.should() at minimum.
// =============================================================

describe("Task 1 - Login functionality", () => {
  // Login Test 1: valid username and password -> lands on inventory page
  it("Login Test 1: logs in with valid credentials and lands on the home page", () => {
    cy.visit("/");
    cy.get("#user-name").type("standard_user");
    cy.get("#password").type("secret_sauce");
    cy.get("#login-button").click();

    // Assert we reached the products/home page.
    cy.url().should("include", "/inventory.html");
    cy.get(".title").should("be.visible").and("have.text", "Products");
  });

  // Login Test 2: incorrect password -> error message appears
  it("Login Test 2: shows an error when the password is incorrect", () => {
    cy.visit("/");
    cy.get("#user-name").type("standard_user");
    cy.get("#password").type("wrong_password");
    cy.get("#login-button").click();

    // Assert the error banner is shown and we did NOT navigate away.
    cy.get('[data-test="error"]')
      .should("be.visible")
      .and("contain.text", "Username and password do not match");
    cy.url().should("not.include", "/inventory.html");
  });

  // Login Test 3: both fields empty -> validation message shown
  it("Login Test 3: shows a validation message when both fields are empty", () => {
    cy.visit("/");
    // Leave username and password blank, just click Login.
    cy.get("#login-button").click();

    cy.get('[data-test="error"]')
      .should("be.visible")
      .and("contain.text", "Username is required");
  });
});

/// <reference types="cypress" />

// =============================================================
// Task 2 - Assertion Practice + Negative Assertion
// Demonstrates different assertion types, each targeting a
// different element on the page.
//   - cy.should('be.visible')
//   - cy.should('have.text', '...')
//   - cy.should('have.attr', '...')
//   - cy.should('not.exist') / cy.should('not.be.visible')
// =============================================================

describe("Task 2 - Assertions", () => {
  // beforeEach Hook: visit the login page before every test in this file
  // so we never repeat cy.visit() inside the individual tests.
  beforeEach(() => {
    cy.visit("/");
  });

  // Assertion 1: be.visible  (targets the login button)
  it("asserts an element is visible (be.visible)", () => {
    cy.get("#login-button").should("be.visible");
  });

  // Assertion 2: have.text  (targets the login logo text)
  it("asserts exact text of an element (have.text)", () => {
    cy.get(".login_logo").should("have.text", "Swag Labs");
  });

  // Assertion 3: have.attr  (targets the username input's placeholder attribute)
  it("asserts an element attribute value (have.attr)", () => {
    cy.get("#user-name").should("have.attr", "placeholder", "Username");
  });

  // Negative Assertion: the error banner should NOT exist before any failed login.
  it("asserts an element does not exist (not.exist)", () => {
    cy.get('[data-test="error"]').should("not.exist");
  });
});

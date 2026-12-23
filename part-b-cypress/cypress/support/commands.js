// ***********************************************
// Custom Commands  (Task 2 - Custom Command exercise)
//
// Reusable commands so tests don't repeat the same steps.
// Docs: https://on.cypress.io/custom-commands
// ***********************************************

/**
 * login(username, password)
 * Fills the username and password fields on the SauceDemo login
 * page and clicks the login button. Used instead of repeating
 * these three steps in every test.
 *
 * Usage:  cy.login('standard_user', 'secret_sauce')
 */
Cypress.Commands.add("login", (username, password) => {
  cy.visit("/");
  cy.get("#user-name").clear().type(username);
  cy.get("#password").clear().type(password);
  cy.get("#login-button").click();
});

/**
 * loginAsStandardUser()
 * Convenience wrapper that logs in with the default valid credentials.
 */
Cypress.Commands.add("loginAsStandardUser", () => {
  cy.login("standard_user", "secret_sauce");
  // Confirm we actually reached the inventory page before continuing.
  cy.url().should("include", "/inventory.html");
});

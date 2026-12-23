package steps;

import shop.Cart;

/**
 * Shared state for a single scenario (Task 2G).
 *
 * PicoContainer creates one fresh World per scenario and injects the same
 * instance into every step/hook class that declares it as a constructor
 * parameter. It holds the cart and the most recently caught exception so a
 * When step can catch an error and a Then step can assert its message.
 */
public class World {
    public Cart cart = new Cart();
    public RuntimeException caughtException = null;
}

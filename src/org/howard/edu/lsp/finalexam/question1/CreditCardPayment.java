package org.howard.edu.lsp.finalexam.question1;

/**
 * A payment strategy that uses credit card.
 */
public class CreditCardPayment implements PaymentStrategy {
    @Override
    public String pay(double amount) {
        return "Credit Card payment: $" + amount;
    }
}

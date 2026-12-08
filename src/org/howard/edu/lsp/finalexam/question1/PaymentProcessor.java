package org.howard.edu.lsp.finalexam.question1;
 
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/**
 * A payment processor that can handle different payment strategies.
 */
public class PaymentProcessor {
    private final Map<String, PaymentStrategy> strategies = new HashMap<>();
    private PaymentStrategy current;

    /**
     * Constructs a PaymentProcessor and registers default payment strategies.
     */
    public PaymentProcessor() {
        registerPaymentType("CREDIT", new CreditCardPayment());
        registerPaymentType("PAYPAL", new PayPalPayment());
        registerPaymentType("BANK", new BankTransferPayment());
    }

    /**
     * Registers a new payment strategy with the given name.
     *
     * @param name     the name of the payment type
     * @param strategy the payment strategy to register
     */
    public void registerPaymentType(String name, PaymentStrategy strategy) {
        strategies.put(name.toUpperCase(Locale.ROOT), strategy);
    }

    /**
     * Sets the payment type to be used for processing payments.
     *
     * @param paymentType the type of payment to use
     */
    public void setPaymentType(String paymentType) {
        PaymentStrategy strategy = (paymentType == null)
                ? null
                : strategies.get(paymentType.toUpperCase(Locale.ROOT));
        if (strategy == null) {
            throw new IllegalArgumentException("Unsupported payment type");
        }
        current = strategy;
    }

    /**
     * Processes a payment of the specified amount using the current payment strategy.
     *
     * @param amount the amount to be paid
     * @return a message indicating the payment type and amount
     */
    public String processPayment(double amount) {
        if (current == null) {
            throw new IllegalStateException("No payment type selected");
        }
        return current.pay(amount);
    }
}


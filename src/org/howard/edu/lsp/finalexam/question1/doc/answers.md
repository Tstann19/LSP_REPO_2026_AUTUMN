### Identify the design pattern used in your refactored implementation. Explain how your implementation demonstrates the pattern.

The design strategy I decided to go with is Strategy. My implementation shows this by separating each Payment method (BankTransfer, CreditCard, Paypal) from one another into separate files.

### Explain why you selected this design pattern and how your refactored design improves upon the original implementation. Your explanation must reference your actual implementation.

I selected Strategy as my design pattern because in the original design pattern it combined a family of algorithms into a conditional statement as well as the user decided which payment method would be used (CreditCard, Paypal, etc).

I refactored my PaymentProcessor.java file to hold each type of payment method as TYPES rather than in a conditional statement:
        registerPaymentType("CREDIT", new CreditCardPayment());
        registerPaymentType("PAYPAL", new PayPalPayment());
        registerPaymentType("BANK", new BankTransferPayment());

And I separated each payment type into their own file as they are their own algorithms. This can prove useful in the future if I wanted to add additional steps to my payment method.

### Suppose Howard University introduces two additional payment methods: Apple Pay and Google Pay. Explain what changes would be necessary in your actual refactored implementation to accommodate these new requirements. Identify the specific classes, interfaces, and methods that would need to be added or modified. You are not required to implement these changes.

If Apple Pay and Google Pay are added as payment methods they'd work the same way as BankTransferPayment, PaypalPayment and more. The classes would be ApplePayPayment.java and GooglePayPayment.java, they'd override the default types and be added into PaymentProcessor.java and be initialized with whatever function.

Other than that, every other functional class would remain the same and nothing would be significantly changed.
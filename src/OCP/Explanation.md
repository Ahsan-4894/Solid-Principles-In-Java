*WHY BadPaymentService SUCKS*
-
->Every new method = modify old PaymentService

-> More if/else makes testing explode

-> Regression bugs appear

-> You MUST re-test all existing methods when adding a new one


*Why GoodPaymentService works*
-
-> Add new method ⇒ just implement interface.
-> No old code changes.
-> Testing is isolated.
-> Just pass object of payment processor at runtime into payment service constructor.
    -> Wanted to pay with stripe? new GoodPaymentService(new StripeProcessor(order));
    -> Wanted to pay with paypal? new GoodPaymentService(new PaypalProcessor(order));
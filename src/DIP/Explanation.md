*WHY BadOrderService KILLS TESTABILITY*
-
-> You cannot mock Stripe

-> The test makes real API calls

-> If Stripe is down → your test fails

-> You cannot plug in EasyPaisa later without changing OrderService

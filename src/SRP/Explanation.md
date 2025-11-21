*Why BadOrderService is HARD TO TEST & MAINTAIN*
-
-> To test “order validation” you are forced to hit: database, email service & inventory update

-> If email service goes down → entire order service test fails

-> A small change (email template) requires you to modify this giant class

-> Every team touching this class causes merge conflicts

*Why GoodOrderService is EASY TO TEST & MAINTAIN*
-
-> You can mock each collaborator
-> Unit tests become simple & reliable
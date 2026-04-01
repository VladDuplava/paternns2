package behavioral;


//Різні способи оплати в App Store (Apple Pay, Card, PayPal).


interface PaymentStrategy { void pay(int amount); }
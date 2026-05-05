public class Payment {
    private Reservation reservation;
    private double amount;
    private String paymentMethod;
    private String paymentStatus;

public Payment(Reservation reservation, double amount, String paymentMethod){
    this.reservation = reservation;
    this.amount = amount;
    this.paymentMethod = paymentMethod;
    this.paymentStatus = "Pending";
}

public void processPayment(){
    paymentStatus = "Paid.";
}

public void refundPayment(){
    paymentStatus = "Refunded";
}

public String getPaymentStatus() {
    return paymentStatus;
}

public String getPaymentDetails(){
    return "Amount: $" + amount + "\nPayment Method: " + paymentMethod + "\nPayment Status: " + paymentStatus;
}

}

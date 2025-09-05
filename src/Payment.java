  public abstract class  Payment {


      private double amount ;

      public Payment(double amount) {
          this.amount = amount;
      }

      public double getAmount() {
          return amount;
      }

      public abstract void processPayment() ;

    public void generateReceipt() {
        System.out.println("Receipt generated for payment of amount: " + amount + "$");
}

}

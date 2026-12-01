package cs.challeng.day14;

public class PaymentDemoReview {
    public interface  Payable{
      void processPayment();

    }

   static abstract class Payment implements Payable{
       private double amount;

       public Payment(double amount){
           if (!Double.isFinite(amount) || amount <= 0) {
               throw new IllegalArgumentException("Invalid payment amount");
           }
            this.amount=amount;
       }

       public double getAmount(){
           return amount;
       }
   }

   static class CreditCardPayment extends Payment {

       public CreditCardPayment(double amount){
           super(amount);
       }
       @Override
       public void processPayment(){
           System.out.println("Processing credit card payment....");
           System.out.println("Amount: "+ getAmount());

        }


    }

   static class MobileMoneyPayment extends Payment {


        public MobileMoneyPayment(double amount){
            super(amount);
        }
        @Override
      public void processPayment(){
            System.out.println("Processing mobile money payment....");
            System.out.println("Amount: "+getAmount());

        }

    }


    public static void main(String[] args) {
        Payment payment1 = new CreditCardPayment(500);
        Payment payment2 = new MobileMoneyPayment(1000);

        try{
            Payment payment3=new MobileMoneyPayment(500);
            payment3.processPayment();
        }catch (IllegalArgumentException e){
            System.out.println("Error: "+e.getMessage());
        }finally{

            System.out.println("Payment operation completed.");
        }

        try{
            Payment payment4=new CreditCardPayment(-200);
            payment4.processPayment();
        }catch (IllegalArgumentException e){
            System.out.println("Error: "+e.getMessage());
        }finally{

            System.out.println("Payment process finished.");
        }


        payment1.processPayment();
        payment2.processPayment();



    }
}

package transaction;

public class Account{
   public int accNo;
   public double bal;
   public Account(int acNo,double bl){
      accNo = acNo;
      bal = bl;
   }
   public void deposit(double amt){
      if(amt>0){
         bal+= amt;
         System.out.println("Deposited amount :"+amt);

      }else{
         System.out.println("Not a valid amount");
      }
   }
   public void withdraw(double amt){
      if(amt>0 && amt<= bal){
         bal-=amt;
         System.out.println("Withdrawn amount : "+amt);
      }else{
         System.out.println("Insufficient Balance");
      }
   }
}

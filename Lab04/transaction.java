package reports;
import transaction.Account;

public class transactionreports{
   public void genRep(Account acc){
      System.out.println("Account Number :"+ acc.accNo);
      System.out.println("Balance :"+ acc.bal);
   }
}

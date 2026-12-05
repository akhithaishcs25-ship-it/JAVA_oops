import transaction.Account;
import reports.transactionreports;

public class code4{
   public static void main(String []args){
      Account acc1 = new Account(2635,12972.98);
      acc1.deposit(1500);
      acc1.withdraw(2000);
      transactionreports report = new transactionreports();
      report.genRep(acc1);
   }
}

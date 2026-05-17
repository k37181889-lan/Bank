import java.util.ArrayList;
import java.util.List;

public class Account {
    private static int count=1000;
    private String accNumber;
    private double balance;

    private List<String> transactions;

    public Account() {
        this.accNumber = "ACC"+(++count);
        this.balance = 0.0;
        this.transactions = new ArrayList<>();
    }
    public void deposit(double amo){
        balance+=amo;
        transactions.add("Deposited:"+amo);

    }
    public boolean withdraw(double amo){
        if(balance>=amo){
            balance-=amo;
            transactions.add("withdrew:"+ amo);
            return true;
        }
        return false;
    }
    public void transfer(Account to,double amo){
        if(withdraw(amo)){
            to.deposit(amo);
            transactions.add("Transferred: "+ amo+"to"+to.getAccNumber());
        }
    }
    public void printTransactions(){
        for(String t : transactions){
            System.out.println(t);
        }
    }
    public double getBalance() {
        return balance;
    }


    public String getAccNumber() {
        return accNumber;
    }
}

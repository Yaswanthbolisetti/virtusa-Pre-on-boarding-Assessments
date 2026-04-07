class Account{
    private int accountNumber;
    private String name;
    private String accType;
    private double balance;
    public Account(String name,String accType,double balance){
        this.name = name;
        this.accType = accType;
        this.balance = balance;
    }

    public int getAccountNumber(){
        return accountNumber;
    }
    public String getName(){
        return name;
    }
    public String getAccType(){
        return accType;
    }
    public double getBalance(){
        return balance;
    }
}

class SavingsAccount extends Account{
    public SavingsAccount(String name, double balance) {
        super(name, "savings", balance);
    }
}
class CurrentAccount extends Account{
    public CurrentAccount(String name,double balance){
        super(name, "current", balance);
    }
}

public class Main {
    public static void main(String[] args){
        // Account acc = new SavingsAccount("yaswanth", 0);
        // int rows = DBManager.createAccount(acc);
        // if(rows == 0){
        //     System.out.println("Acc creation falied");
        // }else{
        //     System.out.println("Acc creation Successful");
        // }

        // try{
        //     DBManager.deposit(1000, 10000,"deposit");
        // }catch(InvalidAmountException e){
        //     System.out.println(e.getMessage());
        // }

        // try{
        //     DBManager.withdraw(1000, 100,"withdraw");
        // }catch(InsufficientBalanceException e){
        //     System.out.println(e.getMessage());
        // }catch(InvalidAmountException e){
        //     System.out.println(e.getMessage());
        // }

        // Account acc2 = new CurrentAccount("Krishna", 5000);
        // DBManager.createAccount(acc2);

        // DBManager.transferMoney(1000, 1002, 2000);
        


        DBManager.transactionHistory(1000);
        


    }
}

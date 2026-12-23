package JavaPractice.ClassPractice;

class BankAccount{
    String AccountHolder;
    int Balance;
    int deposit;

    public int getBalance(){
        return Balance;
    }

    public int deposit(){
        Balance = Balance + deposit ;
        return Balance ;
    }
}

public class Banking {
    public static void main(String[] args) {
        BankAccount balance = new BankAccount();

        balance.Balance = 10000;
        balance.deposit = 200;

        int Balance = balance.getBalance();
        System.out.println(Balance);

        int newBalance = balance.deposit();
        System.out.println(newBalance);


    }
}

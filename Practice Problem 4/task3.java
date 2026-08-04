import java.util.Scanner;

class wallet3{
    private int balance;
    private final int id;
    private static int counter;

    wallet3(){
        this.balance=0;
        this.id=++counter;
    }

    wallet3(int balance){
        this.balance=balance;
        this.id=++counter;
    }

    void deposit(int amount){
        this.balance+=amount;
    }

    void withdraw(int amount){
        this.balance-=amount;
    }
    int getBalance(){
        return balance;
    }
    int getId(){
        return id;
    }
}

public class task3 {
    public static void main(String[] args) {
        wallet3 w1=new wallet3();
        wallet3 w2=new wallet3(400);

        System.out.println("Wallet1 Balance:"+w1.getBalance()+ " "+"ID:"+ w1.getId());
        System.out.println("Wallet2 Balance:"+w2.getBalance()+ " "+"ID:" +w2.getId());
    }
}
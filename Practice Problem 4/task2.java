import java.util.Scanner;

class wallet{
    private int balance;

    int deposit(int amount){
        this.balance+=amount;

        return balance;
    }

    int withdraw(int amount){
        this.balance-=amount;

        return balance;
    }

}

public class task2 {
    static void main(String[] args) {
        wallet w1=new wallet();
        System.out.println(w1.deposit(500));
        System.out.println(w1.withdraw(30));
    }
}
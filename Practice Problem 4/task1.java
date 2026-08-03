import java.util.Scanner;

class wallet{

    int deposit(int balance,int amount){
        return balance+amount;
    }

    int withdraw(int balance ,int amount){
        return balance-amount;
    }

    void main(String[] args) {
        int balance_1=500;
        balance_1=deposit(balance_1,300);

        System.out.println(balance_1);

    }
}
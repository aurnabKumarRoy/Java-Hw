import java.util.Scanner;

class wallet4{
    private int balance;
    private final int id;
    private static int counter;
    private String withdrawMode;

    wallet4(){
        this.balance=0;
        this.id=++counter;
    }
    wallet4(int balance){
        this.balance=balance;
        this.id=++counter;
    }

    void withdraw(int amount){
        this.balance-=amount;
        this.withdrawMode="NONE";
    }
    void withdraw(int amount , String mode){
        this.balance-=amount;
        this.withdrawMode=mode;
    }

    int getId(){
        return id;
    }
    int getBalance(){
        return balance;
    }

    String getMode(){
        return withdrawMode;
    }
}

public class task4 {
    public static void main() {
        wallet4 w1=new wallet4();
        wallet4 w2=new wallet4(500);

        w1.withdraw(50);
        w2.withdraw(20,"ATM");

        System.out.println("Wallet1 Balance:"+w1.getBalance()+ " "+ "ID:" +w1.getId()+ " "+"Mode:"+w1.getMode());
        System.out.println("Wallet2 Balance:"+w2.getBalance()+ " "+ "ID:" +w2.getId()+ " "+"Mode:"+w2.getMode());
    }
}
import java.util.Scanner;
public class problem2{
    public static void main() {
        Scanner sc=new Scanner(System.in);

        String s=sc.next();

        int len=s.length();
        boolean isPalindrom=true;

        for(int i=0;i<len/2;i++){
            if(s.charAt(i)!=s.charAt(len-i-1)){
                isPalindrom=false;
                break;
            }
        }
        if(isPalindrom){
            System.out.println("Palindrom");
        }
        else{
            System.out.println("Not Palindrom");
        }
    }
}
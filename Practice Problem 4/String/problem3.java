import java.util.Scanner;
public class problem3{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.print("Input the String: ");
        String s=sc.next();

        int count=0;
        System.out.print("Input the Character: ");
        char x=sc.next().charAt(0);
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)==x){
                count++;
            }
        }
        System.out.println("The occurrance of Character "+x+" is "+count);
    }
}
package codes;
import java.util.*;

public class Palindrome {

    public static boolean check(int a){

        if(a<0){
            return false;
        }
        int d;
        int rev=0;
        int num=a;
        while(a>0){
            d=a%10;
            rev=rev*10+d;
            a=a/10;
        }

        if(num==rev){
            return true;
        }

        return false;

    }
    public static void main(String[] args) {
        System.out.println("Enter a number :");

        Scanner sc= new Scanner(System.in);

        int a= sc.nextInt();

        System.out.println(check(a));
    }
}

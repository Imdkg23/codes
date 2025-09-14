package codes;
import java.util.*;

public class LastWordLength {

    public static int length(String sent){
        String arr[]=sent.split(" ");
        String last= arr[arr.length - 1];

        return last.length();
    }
    public static void main(String[] args) {
        System.out.println("Enter the string :");
        
        Scanner sc= new Scanner(System.in);

        String sent=sc.nextLine();

        System.out.println(length(sent));
    }
}

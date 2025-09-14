package codes;
import java.util.*;

public class Switch {

    public static void main(String[] args) {
        int n;
        System.out.println("Enter month number :");
        Scanner sc = new Scanner(System.in);
        n= sc.nextInt();

        switch (n) {
            case 3,4,5:
                System.out.println("spring");
                break;
            case 6,7,8:
                System.out.println("Autumn");
                break;
            case 9,10,11:
                System.out.println("winter");
                break;
            case 12,1,2:
                System.out.println("peak winter");
                break;
        
            default:
                System.out.println("Invalid");
                break;
        }
    }

    
}

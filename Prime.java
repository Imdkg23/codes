
import java.util.*;

public class Prime {

    public static void prime(int m, int n){
        int count;
        for(int i=m; i<=n;i++){
            count=0;
            for(int j=1;j<=n;j++){
                if(i%j==0){
                    count++;
                }
            }

            if(count<=2){
                System.out.println(i);
            }

        }
        
    }

    public static void main(String[] args) {

        int m,n;
        System.out.println("Enter the range :");
        Scanner sc= new Scanner(System.in);
        m=sc.nextInt();
        n=sc.nextInt();
        
        prime(m,n);
    }
    
}

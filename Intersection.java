
import java.util.*;

public class Intersection {

    public static int intersection(int arr[],int arr2[],int n,int m){
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(arr[i]==arr2[j]){
                    System.out.println(arr[i]);
                }
            }
        }
        return 0;
    }
    public static void main(String[] args) {
        System.out.println("Enter the size of first Array :");
        Scanner sc=new Scanner(System.in);

        int n=sc.nextInt();

        int arr[]=new int[n];
        System.out.println("Enter the Elements of array 1 :");

        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Enter the size of second Array :");
        

        int m=sc.nextInt();

        int arr2[]=new int[m];
        System.out.println("Enter the Elements of array 2 :");

        for(int i=0;i<m;i++){
            arr2[i]=sc.nextInt();
        }

        intersection(  arr,arr2,n,m );


    }
}

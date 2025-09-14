package codes;
import java.util.*;


public class Union {

    public static HashSet<Integer> union(int arr[],int arr2[],int m,int n){
        HashSet<Integer> set1=new HashSet<>();
        

        for(int i=0;i<n;i++){
            set1.add(arr[i]);
        }
        for(int j=0;j<m;j++){
            set1.add(arr2[j]);
        }

        return set1;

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
        HashSet<Integer>set=union(  arr,arr2,m,n );
        System.out.println(set);
        
    }
}

package codes;
import java.util.*;

public class Binary {

    public static int search(int n, int arr[],int key){

        int left=0;
        int right=n-1;

        while(left<=right){
        int mid = left + (right - left) / 2;

        if(key==arr[mid]){
            return mid;
        }

        else if(arr[mid]<key){
            left=mid+1;
        }

        else if(arr[mid]>key){
            right=mid-1;
        }

        


    }

    return -1;

        

    }
    public static void main(String[] args) {

        
        
        System.out.println("Enter the size of array :");
        Scanner sc= new Scanner (System.in);
        int n = sc.nextInt();
        int[] arr = new int[n]; 

        System.out.println("Enter the sorted elements of the array :");

        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter the key :");

        int key=sc.nextInt();

        System.out.println(search(n, arr, key));
        
    }
}

package codes;
import java.util.Arrays;
public class Array {
    public static void newArray(int n, int arr[]){
        int arr2[]=new int[8];        
            for(int j=0;j<n;j++){
                arr2[j]=arr[j];
            }
            for(int j=0;j<n;j++){
                arr2[j+n]=arr[j];
            }
                System.out.println(Arrays.toString(arr2));
    }
    public static void main(String[] args) {
        int n=4;
        int arr[]={1,2,3,4};
        newArray(n,arr);
    }
}

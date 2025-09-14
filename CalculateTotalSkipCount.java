
import java.util.Stack;

public class CalculateTotalSkipCount {

    public static int calcutaleSkipCount(int n,int arr[]){
        int count=0;
        Stack <Integer> stack=new Stack<>();

        for(int i=0;i<n;i++){
            while(!stack.isEmpty() && arr[i]>stack.peek()){
                count++;
                stack.pop();
            }
            stack.push(arr[i]);
        }
        return count;
    }
    public static void main(String[] args) {
        int n=6;
        int arr[]={3,1,4,2,5,1};

        System.out.println(calcutaleSkipCount(n,arr));
    }
}

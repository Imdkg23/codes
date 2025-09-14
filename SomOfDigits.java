package codes;
public class SomOfDigits {

    public static int sum(int n){
        int sum=0;
        int temp=n;
        int digit;

        if(n<10){
            return n;
        }

        while(temp>0){
            digit=temp%10;
            sum=sum+digit;
            temp=temp/10;
        }

        return sum;
    }

    public static void main(String[] args) {
        int n=123;

        System.out.println(sum(n));
    }
    
}

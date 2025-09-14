package codes;
public class Color2 {

    public static int color(int n,int a[],int count){
        
        for(int i=0; i<n-1;i++){

            if(a[i]%2!=0 && a[i+1]%2==0){
                count ++;
            }

        }
        return count;

        

    }

    public static void main(String args[]){
        
        int a[]={1,2,1,6,10,9};

        int n=a.length;
        int count=0;

        System.out.println(color(n,a,count)); 
    }
}

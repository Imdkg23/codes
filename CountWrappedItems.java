package codes;
public class CountWrappedItems {

    public static int count(String s){
        int count=0;
        for(int i=1;i<s.length();i++){
            if(Character.isDigit(s.charAt(i-1))&&Character.isLowerCase(s.charAt(i)) && Character.isDigit(s.charAt(i+1))){
                count++;
            }
        }
        return count;
    }
    public static void main(String[] args) {
        String s="bd28gd29d92e0db1n9n01h10";

        System.out.println(count(s));
    }
}

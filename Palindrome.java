public class Palindrome {
    public static String calculate(int n){
        if(n==0 || n==1){
            return "1";
        }
        else{
            return n + " " + calculate(n-1);
        }
    }
    public static void main(String[] args){
        System.err.println(calculate(5));
    }
}
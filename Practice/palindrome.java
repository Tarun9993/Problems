package COG_PRAC;

public class palindrome {
    public static void main(String[] args) {
        String str = "madamzas";
        int num = 12121;
//        boolean ans = fun(str);
        boolean ans = numPalindrome(num);
        System.out.println(ans);
    }
    public static boolean fun(String str){
        int low = 0;
        int high = str.length()-1;
        while(low <= high){
            if(str.charAt(low) != str.charAt(high)){
                return false;
            }
            low++;
            high--;
        }
        return true;
    }
    public static boolean numPalindrome(int num){
        int original = num;
        int rev = 0;
        while(num != 0){
            int rem = num % 10;
            rev = rev * 10 + rem;
            num /= 10;
        }
        return original == rev;
    }
}

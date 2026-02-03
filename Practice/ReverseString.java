package COG_PRAC;

public class ReverseString {
    public static void main(String[] args){
        String str = "Hello";
        String ans = reverseString2(str);
        System.out.println(ans);
    }
    public static String reverseString(String str){
        int low = 0;
        int high = str.length()-1;
        char[] arr = str.toCharArray();
        while (low < high){
            char temp = arr[low];
            arr[low] = arr[high];
            arr[high] = temp;
            low ++;
            high--;
        }
        return new String(arr);
    }

    public static String reverseString2(String str){
        String rev = "";
        for (int i = str.length()-1; i >=0 ; i--) {
            rev  += str.charAt(i);
        }
        return rev;
    }
}

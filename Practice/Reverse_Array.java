package COG_PRAC;

public class Reverse_Array {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6};
        int[] ans = reverseArray(arr);
        for (int i = 0; i < ans.length; i++) {
            System.out.print(ans[i] +" ");
        }
    }
    public static int[] reverseArray(int[] arr){
        int left = 0;
        int right = arr.length-1;
        while (left <= right){
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
        return arr;
    }
}

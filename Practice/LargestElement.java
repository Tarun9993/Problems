package COG_PRAC;

public class LargestElement {
    public static void main(String[] args) {
        int[] arr = {1,1,2,3,4,4,4,5,5,6,7};
        int ans = maxElement(arr);
        int small = minElement(arr);
        System.out.println(ans);
        System.out.println(small);
    }
    public static int maxElement(int[] arr){
        int max = Integer.MIN_VALUE;
        for(int i=0; i<arr.length; i++){
            if(arr[i] > max){
                max = arr[i];
            }
        }
        return max;
    }

    public static int minElement (int[] arr){
        int min = Integer.MAX_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] < min){
                min = arr[i];
            }
        }
        return min;
    }
}

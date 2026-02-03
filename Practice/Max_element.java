package COG_PRAC;

public class Max_element {
    public static void main(String[] args) {
        int[] arr = {2,4,1,554,2,45,23};
        int ans = secondMax(arr);
        System.out.println(ans);
    }
    public static int max(int[] arr){
        int max = Integer.MIN_VALUE;
        for(int i=0; i<arr.length; i++){
            if(arr[i] > max){
                max = arr[i];
            }
        }
        return max;
    }

    public static int secondMax(int[] arr){
        int max = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;
        for(int i=0; i<arr.length; i++){
            if(arr[i] > max){
                second = max;
                max = arr[i];
            }
            if(arr[i] > second && arr[i] != max){
                second = arr[i];
            }
        }
        return second;
    }
}

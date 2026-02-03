package COG_PRAC;

public class Three {
    public static void main(String[] args) {
        int[] arr = {1,2,1,3,5,2,4,2};
        int ans = subArray(arr);
        System.out.println(ans);
    }
    public static int subArray(int[] arr){
        int count = 0;

        for (int i = 0; i < arr.length - 2; i++) {
            int first = arr[i];
            int middle = arr[i + 1];
            int third = arr[i + 2];

            if (first + third == middle) {
                count++;
            }
        }

        return count;
    }
}

package COG_PRAC;

public class Missing_NUM {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 5,6,7};
        int ans = fun1(arr);
        System.out.println(ans);
    }
    public static int fun1(int[] arr){
        int n = arr.length + 1;
        int actualAns = n * (n + 1) / 2;
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }

        return actualAns - sum;
    }

}

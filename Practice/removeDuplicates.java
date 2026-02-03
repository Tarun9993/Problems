package COG_PRAC;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Objects;

public class removeDuplicates {
    public static void main(String[] args) {
        int[] arr = {1,1,2,3,4,4,4,5,5,6,7};
        int[] ans = fun(arr);
        for (int i = 0; i < ans.length; i++) {
            System.out.print(ans[i] +" ");
        }
    }
    public static int[] fun(int[] arr){
        int n = arr.length;
        Arrays.sort(arr);

        int i = 0;
        for (int j=1; j<n; j++){
            if(arr[i] != arr[j]){
                i++;
                arr[i] = arr[j];
            }
        }

        int[] res = new int[i + 1];
        for (int j = 0; j < res.length; j++) {
            res[j] = arr[j];
        }
        return res;
    }
}

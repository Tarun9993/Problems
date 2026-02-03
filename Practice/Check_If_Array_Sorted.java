package COG_PRAC;

public class Check_If_Array_Sorted {
    public static void main(String[] args) {
        int[] arr = {1,4,13};
        boolean flag = true;
        for (int i = 0; i < arr.length-1; i++) {
            if(arr[i] > arr[i+1]) {
                flag = false;
                break;
            }
        }
        if (flag){
            System.out.println("Sorted Array");
        }else {
            System.out.println("Not Sorted Array");
        }
    }
}

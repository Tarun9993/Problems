package COG_PRAC;

public class BinarySearch {
    public static void main(String[] args){
        int[] arr = {1,2,3,5,7,8,33,55,77};
        int ans = binarySearch(arr,30);
        System.out.println(ans);
    }
    public static int binarySearch(int[] arr,int key){
        int low = 0;
        int high = arr.length-1;
        while(low <= high){
            int mid = (low + high) /2;
            if(arr[mid] == key){
                return arr[mid];
            }else if(arr[mid] > key){
                high = mid - 1;
            }else{
                low = mid + 1;
            }
        }
        return -1;
    }
}

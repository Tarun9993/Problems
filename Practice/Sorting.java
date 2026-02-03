
//Bubble Sort Definition (Simple)
//
//Bubble Sort is a simple sorting algorithm in which adjacent elements are compared and swapped if they are in the wrong order.
////This process is repeated for all elements until the array is sorted.
////
////🔹 How it Works (Step by Step)
////
////Start from the first element of the array.
////
////Compare it with the next element.
////
////If the first element is greater than the second (for ascending order), swap them.
////
////Move to the next pair and repeat.
////
////After the first pass, the largest element "bubbles up" to the end.
////
////Repeat the process for the remaining elements until the entire array is sorted.

package COG_PRAC;

public class Sorting {
    public static void main(String[] args){
        int[] arr = {1,7,4,8,2,58,18,23};
        int length = arr.length;
        System.out.println("Before sorting");
        for(int num : arr){
            System.out.print(num +" ");
        }
        //Sorting
        for(int i=0; i<length; i++){
            for(int j=0; j<length - i -1 ; j++){
                if(arr[j] > arr[j+1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        System.out.println();
        System.out.println("After sorting");
        for(int num : arr){
            System.out.print(num +" ");
        }
    }
}

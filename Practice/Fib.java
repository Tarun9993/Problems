package COG_PRAC;

public class Fib {
    public static void main(String[] args){
//        System.out.println(fibonacciSeries(5));
        fib(6);
        fibonacciSeries(6);
    }

    public static void fibonacciSeries(int n)
    {
        int first = 0;
        int second = 1;
        System.out.print(first +" " + second+ " ");
        for (int i = 2; i < n; i++) {
            int temp = second;
            second = first + second;
            first = temp;
            System.out.print(second +" ");
        }
    }
    public static void fib(int n){
        int first = 0;
        int second = 1;
        for(int i=2; i<n; i++){
            int temp = second;
            second = first + second;
            first = temp;
        }
        System.out.println(second);
    }
}

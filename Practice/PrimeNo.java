package COG_PRAC;

public class PrimeNo {
    public static void main(String[] args){
        boolean ans = isPrime(7);
        System.out.println(ans);
    }
    public static boolean isPrime(int n){
        if(n <= 1){
            return false;
        }
        for (int i = 2; i<n; i++){
            if(n % i == 0){
                return false;
            }
        }
        return true;
    }
}

//class Main {
//    public static void main(String[] args) {
//        int n = 13;
//        boolean isPrime = true;
//
//        if (n <= 1) isPrime = false;
//
//        for (int i = 2; i * i <= n; i++) {
//            if (n % i == 0) {
//                isPrime = false;
//                break;
//            }
//        }
//
//        if (isPrime)
//            System.out.println(n + " is a prime number");
//        else
//            System.out.println(n + " is not a prime number");
//    }
//}

//class Main {
//    public static void main(String[] args) {
//        int n = 13;
//        int count = 0;
//        for(int i=1; i*i<=n; i++){
//            if(n % i == 0){
//                count++;
//            }
//        }if(count == 2){
//            System.out.println(n +" It is  an prime number");
//        }else{
//            System.out.println(n +" It is not an prime number");
//        }
//    }
//}

//class Main {
//    public static void main(String[] args) {
//        int num = 100;
//        for(int i=2; i<=num; i++){
//            boolean ans = isPrime(i);
//            if(ans){
//                System.out.print(i+ " ");
//            }
//        }
//    }
//    public static boolean isPrime(int n){
//        for(int i=2; i< n; i++){
//            if(n % i == 0){
//                return false;
//            }
//        }
//        return true;
//    }
//}


//class Main {
//    public static void main(String[] args) {
//        int num = 2;
//        int count = 0;
//        while(count < 10){
//            if(isPrime(num)){
//                System.out.print(num+" ");
//                count++;
//            }
//            num++;
//        }
//    }
//
//    public static boolean isPrime(int n){
//        for(int i=2; i< n; i++){
//            if(n % i == 0){
//                return false;
//            }
//        }
//        return true;
//    }
//}
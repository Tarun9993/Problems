package COG_PRAC;

public class Leap_Year {
    public static void main(String[] args) {
        int year = 2000;
        if((year % 400 == 0) || (year % 100 != 0 && year % 4 == 0)){
            System.out.println(year +" is an leaf year");
        }else{
            System.out.println(year +" is not an leaf year");
        }
    }
}

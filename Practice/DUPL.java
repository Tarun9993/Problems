package COG_PRAC;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class DUPL {

    public static void main(String[] args) {
        ArrayList<Integer> A = new ArrayList<>();
        A.add(1);
        A.add(2);
        A.add(7);
        A.add(2);
        int ans = repeatedNumber(A);
        System.out.println(ans);
    }

        // DO NOT MODIFY THE LIST. IT IS READ ONLY
        public static int repeatedNumber(final List<Integer> A) {
            Collections.sort(A);
            for(int i=0; i<A.size()-1; i++){
                if(A.get(i) == A.get(i+1)){
                    return i;
                }
            }
            return -1;
        }

}

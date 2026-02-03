package COG_PRAC;

import java.util.HashMap;

public class Anagrams {
    public static void main(String[] args) {

        String s1 = "anagram";
        String s2 = "nagaram";

        if(s1.length() != s2.length()){
            System.out.println("Not an Anagram");
        }

        HashMap<Character,Integer> map1 = new HashMap<>();
        HashMap<Character,Integer> map2 = new HashMap<>();

        for(int i=0; i<s1.length(); i++){
            char ch1 = s1.charAt(i);
            char ch2 = s2.charAt(i);
            map1.put(ch1,map1.getOrDefault(ch1,0) + 1);
            map2.put(ch2,map2.getOrDefault(ch2,0) + 1);
        }
        if(!map1.equals(map2)){
            System.out.println("Not an Anagram");
        }else{
            System.out.println("Is an Anagram");
        }
    }


}

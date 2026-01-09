package Array;

public class AnagramCheck {
    public static void main (String[]args){
        String s = "listen";
        String t = "silent";

        if (Anagram(s,t)){
            System.out.println("Anagram Verified");
        }
        else{
            System.out.println("Anagram Not Verified");
        }   

        }

        static boolean Anagram (String s, String t){
         if ( s.length() != t.length()){
            return false;
         }

         int[] count = new int[26];

         for(int i=0; i< s.length(); i++){
            count[s.charAt(i)- 'a']++;
            count[s.charAt(i)- 'a']--;
         }

         for(int c : count ){
            if (c != 0)
                return false;
         }
         return true;

    }
}
// Time complexity = o(n)
//space complixity = o(1)
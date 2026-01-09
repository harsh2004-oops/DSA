package  Array;

public class PalindromCheck {
    public static void main (String[]args){
        String str = "madam";

        if (isPalindrome (str)){
            System.out.println("The String is Palindrome");
        }
        else {
            System.out.println("The String is not Palindrome");
        }
    }

    static boolean isPalindrome (String str ){
        int start =0;
        int end = str.length()-1;
        
        while(start < end ){
            if (str.charAt(start) != str.charAt(end)) {
                return false;
            }

            start ++;
            end --;

        }

     return true;
    }
}


// Time complexity = o(n)
//space complixity = o(1)
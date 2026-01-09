package  Array;

public class LongestCommonPrefix {
    public static void main (String[]args){
        String [] str = {"flower","flow","flight"};

        String result = Longestcommonprefix(str);
        System.out.println("Longest Common String : " + result);
    }

        static String Longestcommonprefix (String[] str){
        if (str ==null || str.length==0)
            return " ";

            String prefix = str[0];

        for (int i = 1; i < str.length; i++) {
            while (!str[i].startsWith(prefix)) {
                prefix = prefix.substring(0, prefix.length() - 1);

                if (prefix.isEmpty())
                    return "";
            }
        }
        return prefix;
    }
    
    }



    // Time complexity = o(n*m)
   //space complixity = o(1)   
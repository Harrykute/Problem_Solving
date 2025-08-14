package leetcode;


//1832. Check if the Sentence Is Pangram
//Easy
//        Topics
//premium lock icon
//        Companies
//Hint
//A pangram is a sentence where every letter of the English alphabet appears at least once.
//
//Given a string sentence containing only lowercase English letters, return true if sentence is a pangram, or false otherwise

public class LeetCode1832 {

    public static void main(String[] args) {

        String sentense = "uwqohxamknblecdtzpisgvyfjr";
        boolean isPangram = checkIfPangram(sentense);
        System.out.println(isPangram);
    }

    public static boolean checkIfPangram(String sentence) {

        char[] sentenceChar = sentence.toCharArray();
        int count = 0;
        char charCheck='a';
        for (int i = 0; i <sentenceChar.length ; i++) {
            boolean isCharPresent = false;
            if(charCheck == sentenceChar[0]) {
                isCharPresent = true;
                charCheck++;
                i=0;
            } else if (charCheck == sentenceChar[i]) {
                isCharPresent = true;
                charCheck++;
                i=0;
            }


            if(isCharPresent){
                count++;
            }

        }
        if(count == 26){
            return true;
        }else{
            return false;
        }
    }



}

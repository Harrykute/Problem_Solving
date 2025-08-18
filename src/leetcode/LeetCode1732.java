package leetcode;

import java.util.Arrays;

public class LeetCode1732 {

    public static void main(String[] args) {

        int[] gain = {-5,1,5,0,-7};

        int gaina = largestAltitude(gain);

        System.out.println(gaina);

    }

    public static int largestAltitude(int[] gain) {

        int[] altitude = new int[gain.length+1];

        int end = gain.length;

        for (int i = 0; i <end ; i++) {
            int indexAltitude = i+1;
            altitude[indexAltitude] = gain[i] + altitude[indexAltitude-1];
        }
        //System.out.println(Arrays.toString(altitude));

        int max = Integer.MIN_VALUE;

        for (int i = 0; i <altitude.length ; i++) {
            if(max<altitude[i]){
                max=altitude[i];
            }
        }
        return max;
    }
}

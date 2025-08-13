package leetcode;

import java.util.ArrayList;
import java.util.List;

public class LeetCode1431 {

    public static void main(String[] args) {

        int[] arr = {2,3,5,1,3};
        List<Boolean> list = new ArrayList<>();
        list=kidsWithCandies(arr,3);
        System.out.println(list);
    }

    public static List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {

        ArrayList<Boolean> list = new ArrayList<>();
         int sum=0;
         int max=0;
        //max of array(candies)
        for (int i = 0; i <candies.length ; i++) {
            if(max<candies[i]){
                max=candies[i];
            }
        }

        for (int i = 0; i <candies.length ; i++) {
            sum = extraCandies + candies[i];
            if(max<=sum){
                list.add(true);
            }else{
                list.add(false);
            }
        }

      return list;
    }

}

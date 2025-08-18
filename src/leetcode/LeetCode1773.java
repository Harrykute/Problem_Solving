package leetcode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class LeetCode1773 {

    public static void main(String[] args) {

        List<List<String>> list = new ArrayList<>();

        list.add(Arrays.asList("phone", "blue", "pixel"));
        list.add(Arrays.asList("computer", "silver", "lenovo"));
        list.add(Arrays.asList("phone", "gold", "iphone"));

        int count = countMatches(list,"type","phone");
        System.out.println(count);

    }

    public static int countMatches(List<List<String>> items, String ruleKey, String ruleValue) {

        int count = 0;
        int ruleKeyInt = 0;

        if(ruleKey.equals("type")){
            ruleKeyInt =  0;
        } else if (ruleKey.equals("color")) {
            ruleKeyInt = 1;
        } else if (ruleKey.equals("name")) {
            ruleKeyInt=2;
        }

        for (List<String> aItem : items){
            for (int i = 0; i < aItem.size() ; i++) {
                if(i == ruleKeyInt && aItem.get(i).equals(ruleValue) ){
                  count ++;
                }
            }
//             if(aItem.contains(ruleValue) && ){
//                 count++;
//             }
        }

     return count;
    }
}

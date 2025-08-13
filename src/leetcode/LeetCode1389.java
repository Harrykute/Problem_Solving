package leetcode;

import java.util.ArrayList;

public class LeetCode1389 {

    public static void main(String[] args) {

        int[] nums = {0,1,2,3,4};
        int[] index = {0,1,2,2,1};
        int[] target = createTargetArray(nums,index);

        for (int i = 0; i <target.length ; i++) {
            System.out.println(target[i]);
        }
    }

    public static int[] createTargetArray(int[] nums, int[] index) {

        int[] target = new int[nums.length];

//        int start = 0;
//        int end = index.length;
//        boolean isRepatIndex = false;
//        while (start<end){
//            int num = nums[start];
//            int indexNum = index[start];
//            target[indexNum] = num;
//            start++;
//        }

        ArrayList<Integer> list = new ArrayList<>();
        for (int i = 0; i <index.length ; i++) {
            list.add(index[i],nums[i]);
        }

        for (int i = 0; i <index.length ; i++) {
            target[i] = list.get(i);
        }
       return target;
    }

    public static void swap(int arr[],int index1 , int index2){
        int temp = arr[index1];
        arr[index1] = arr[index2];
        arr[index2] = temp;
    }
}

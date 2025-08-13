package arrayaandarraylist;

public class MaximumArrayElement {

    public static void main(String[] args) {

        int[] arr = {1,2,3,5,6,1,2};
        int max=0;
        //maximum element in array

        for (int i = 0; i < arr.length ; i++) {
            if(max<arr[i]){
                max=arr[i];
            }
        }
        System.out.println(max);

    }
}

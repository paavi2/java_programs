package interview.logicalpgms.arrays;

import java.util.Arrays;

public class MajorityElement {

    public static int majorityElement(int[] nums) {
        Arrays.sort(nums);
        int element = nums[0];
        int previousCount = 0;
        int currentCount = 0;
        int n = nums.length/2;
        for(int i=0; i< nums.length-1; i++){
            if(nums[i] == nums[i+1]){
                currentCount++;
                previousCount = Math.max(previousCount,currentCount);
                if(currentCount >= previousCount && currentCount >= n){
                    element = nums[i];
                }
            }else{
                currentCount = 0;
            }

        }
        return element;
    }

    public static void main(String[] args) {
        System.out.println(majorityElement(new int[]{6,6,6,7,7,7}));
    }
}

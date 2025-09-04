package interview.logicalpgms.arrays;

import java.lang.reflect.Array;
import java.util.Arrays;

public class RotateArray {

    public static void rotateWithBruteForce(int[] nums, int k) {
        System.out.println("Input array => "+ Arrays.toString(nums));
        k = k % nums.length;
        int outPut[] = new int[nums.length];
        for(int i=0; i<k; i++){ //Initializing first k elements
            outPut[i] = nums[nums.length-k+i];
        }
        for(int i=0; i<nums.length-k; i++){
            outPut[i+k] = nums[i];
        }
        for(int i=0; i<nums.length; i++){
            nums[i] = outPut[i];
        }
        System.out.println("Rotated array => "+Arrays.toString(nums));
    }

    public static void main(String[] args) {
        rotateWithBruteForce(new int[]{1,2,3,4,5,6,7},3);
    }
    
}

package interview.logicalpgms.arrays;

import java.util.Arrays;

/*
* Given an integer array nums, return an array answer such that answer[i] is equal to the product of all the elements of nums except nums[i].

The product of any prefix or suffix of nums is guaranteed to fit in a 32-bit integer.

You must write an algorithm that runs in O(n) time and without using the division operation.



Example 1:

Input: nums = [1,2,3,4]
Output: [24,12,8,6]
Example 2:
Input: nums = [-1,1,0,-3,3]
Output: [0,0,9,0,0]
* */
public class ProductOfArrayExceptSelf {

    public static void main(String[] args) {
        productExceptSelf(new int[]{1,2,3,4});
    }

    //O(n^2)
    public static int[] productExceptSelf(int[] nums) {
        int answer[] = new int[nums.length];
        for(int i=0; i<nums.length; i++){
            answer[i] = getProduct(nums,i);
        }
        System.out.println("Input Array => "+ Arrays.toString(nums));
        System.out.println("Product Array except self => "+ Arrays.toString(answer));

        return answer;
    }

    static int getProduct(int nums[], int index){
        int product = 1;
        for(int i=0; i<nums.length; i++){
            if(i != index)
                product = product*nums[i];
        }
        return product;
    }


    //O(n)
    //ans[0] = 2*3*4;
    //ans[1] = 1*3*4;
    //ans[2] = 1*2*4;
 }

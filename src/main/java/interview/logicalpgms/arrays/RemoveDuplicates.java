package interview.logicalpgms.arrays;


import java.util.Arrays;

//Case 1 ==> Input: nums = [3,2,2,3], val = 3
//Output: 2, nums = [2,2,_,_]
//Explanation: Your function should return k = 2, with the first two elements of nums being 2.
//It does not matter what you leave beyond the returned k (hence they are underscores).
public class RemoveDuplicates {

    public static int removeDuplicatesWithForLoop(int ar[], int val){
        int j = 0;
        System.out.println("Input array : "+Arrays.toString(ar));
        int outArray[] = new int[ar.length]; //With extra array
        for(int i=0; i<ar.length; i++){
            if(ar[i] != val){
                outArray[j] = ar[i];
                j++;
            }
        }
        ar = Arrays.copyOf(outArray,j);
        System.out.println("After removing duplicates : Output => "+Arrays.toString(ar));
        return j;
    }

    public static int removeDuplicatesWithForLoop1(int ar[], int val){
        int j = 0;
        System.out.println("Input array => "+Arrays.toString(ar));
        //without extra array
        for(int i=0; i<ar.length; i++){
            if(ar[i] != val){
                ar[j] = ar[i];
                j++;
            }
        }
        ar = Arrays.copyOf(ar,j);
        System.out.println("output array => "+Arrays.toString(ar));
        return j;
    }

    public static int removeDuplicatesWithWhileLoop(int ar[], int val){
        int j = 0;
        System.out.println("Input array => "+Arrays.toString(ar));
        int outArray[] = new int[ar.length];
        int i = 0;
        while(i<ar.length){
            if(ar[i] != val){
                outArray[j] = ar[i];
                j++;
            }
            i++;
        }
        System.out.println("output array => "+Arrays.toString(outArray));
        return j;
    }

    public static void main(String[] args) {
        System.out.println("removeDuplicatesWithForLoop==>"+removeDuplicatesWithForLoop(new int[]{3,2,2,3},3));
    }
}

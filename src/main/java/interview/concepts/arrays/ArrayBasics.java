package interview.concepts.arrays;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ArrayBasics {

    public static void main(String[] args) {
        //Array declaration
        int arr[] = new int[3];
        //Array initialization
        arr[0] = 1;
        arr[1] = 10;
        arr[2] = 1;
        Arrays.sort(arr);
//        System.out.println("Intital Array ===> "+Arrays.toString(arr));
        //Convert Array to List
        List list = Arrays.asList(arr);
        System.out.println("Array converted to List => "+list.get(0));

        Object out[] = list.toArray();
        System.out.println("List converted to Array => "+Arrays.toString(out));



    }
}

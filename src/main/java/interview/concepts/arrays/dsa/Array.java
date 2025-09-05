package interview.concepts.arrays.dsa;

import java.util.Arrays;

public class Array {

    int []ar = new int[2];
    int index = 0;
    //insert method
    //removeAt method
    //indexOf method
    //max -> largest value
    //intersect -> common values in 2 arrays
    //reverse

    public void insert(int a){
        if(ar.length == index){
            int tempArray[] = new int[index*2];
            for(int i=0; i<index; i++){
                tempArray[i] = ar[i];
            }
            ar = tempArray;
        }
        ar[index++] = a;
    }

    public void removeAt(int deleteIndex){
        for(int i=deleteIndex; i<index; i++){
            ar[i] = ar[i+1];
        }
        index--;
    }

    public int indexOf(int element){
        for(int i=0; i<index; i++){
            if(ar[i] == element)
                return i;
        }
        return -1;
    }

    public String toString(){
        int temp[] = new int[index];
        for(int i=0; i<index; i++){
            temp[i] = ar[i];
        }
        return Arrays.toString(temp);
    }

    public static void main(String[] args) {
        Array array = new Array();
        array.insert(10);
        array.insert(20);
        array.insert(30);
        System.out.println("Initial Array => "+array);
        array.removeAt(1);
        System.out.println("After removal => "+array);
        System.out.println("Index of => "+array.indexOf(0));
    }

}

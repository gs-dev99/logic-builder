package com.gaurav.logic_builder.TwoPointer;

public class TwoSum {

    public static void main(String[] args) {

        int[] arr = {1,2,3,4,5};
        int target = 7;

//      #Brute Force
        for(int i=0; i<arr.length; i++){
            for(int j=i+1; j<arr.length; j++){
                if(arr[i] + arr[j] == target){
                    System.out.println("Result : " +arr[i] +" & " + arr[j]);
                }
            }
        }

// Solve with single loop - Two Pointer approach
        //TODO: Two pointer works only if array is sorted.
        // two pointer nothing means two variable - suppose left & right
        // Preserve the original indexes - Ex: [3,2,4] k=6 -> original answer {1,2} but after sorting {0,2}

//TODO: Steps:
//                Get size of array i.e. n
//                Declare the 2D array EX: int[][] numWithIndex = new int [n][2];
//                2D means array inside array


//        Comparator -> Used to sort Objects or arrays
 //       Leetcode : 1, 532,

    }
}

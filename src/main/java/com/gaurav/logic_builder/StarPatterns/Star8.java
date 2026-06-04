package com.gaurav.logic_builder.StarPatterns;


/*
Print Pyramid stars
     bbbb*
    bbb*b*b*
    bb*b*b*b*b*
    b*b*b*b*b*b*b*

*/
public class Star8 {
    public static void main(String[] args) {
//        Print spaces n-i
//        Print Star 2*i -1
//        Jump to the next line

        int n = 5;
        for (int i = 1; i < n; i++) {
            for (int j = 0; j <= n - i-1; j++) {
                System.out.print("b");
            }
            for (int k = 0; k < 2 * i - 1; k++) {
                System.out.print("b*");
            }
            System.out.println();
        }

    }
}

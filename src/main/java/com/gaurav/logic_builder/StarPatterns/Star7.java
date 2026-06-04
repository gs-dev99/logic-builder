package com.gaurav.logic_builder.StarPatterns;


/*
Print Pyramid stars
         *
       * * *
     * * * * *
   * * * * * * *


*/
public class Star7 {
    public static void main(String[] args) {
//        Print spaces n-i
//        Print Star 2*i -1
//        Jump to the next line

        int n = 5;
        for (int i = 1; i < n; i++) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print("  ");
            }
            for (int k = 0; k < 2 * i - 1; k++) {
                System.out.print(" *");
            }
            System.out.println();
        }

    }
}

package com.gaurav.logic_builder.StarPatterns;


/*
Print Odd stars
 *
 ***
 *****
 *******
 *********

*/
public class Star6 {
    public static void main(String[] args) {

        int n = 10;
        for (int i = 1; i <= n; i+=2) { //ROWS Control
            for (int j = 1; j <= i; j++)
             {
                    System.out.print("*");
                }
            System.out.println();
        }


        // OR
        for (int i = 1; i <= 10; i += 2) {
            System.out.println("*".repeat(i));
        }
    }
}

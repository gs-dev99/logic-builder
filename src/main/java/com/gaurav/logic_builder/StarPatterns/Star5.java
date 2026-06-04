package com.gaurav.logic_builder.StarPatterns;


/*
Print Even stars
 **
 ****
 ******
 ********
 **********

*/
public class Star5 {
    public static void main(String[] args) {

        int n = 10;
        for (int i = 2; i <= n; i+=2) {
            for (int j = 1; j <= i; j++)
             {
                    System.out.print("*");
                }
            System.out.println();
        }


        // OR
        for (int i = 2; i <= 10; i += 2) {
            System.out.println("*".repeat(i));
        }
    }
}

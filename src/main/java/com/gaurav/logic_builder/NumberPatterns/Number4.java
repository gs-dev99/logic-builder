package com.gaurav.logic_builder.NumberPatterns;

public class Number4 {

    /*
         1
         2 3
         4 5 6
         7 8 9 0
         1 2 3 4 5
         6 7 8 9 0 1
         2 3 4 5 6 7 8
         9 0 1 2 3 4 5 6

    */
    public static void main(String[] args) {
        int num =1;
        for (int i = 1; i <= 8; i++) {
            for (int j = 1; j <= i; j++) {

                if(num>9) {
                    num = 0;
                }
                System.out.print(" " +num);
                num++;
            }
            System.out.println();
        }
    }
}


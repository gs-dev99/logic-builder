package com.gaurav.logic_builder.NumberPatterns;

public class Number6 {

    /*
         1
         0 1
         0 1 0
         1 0 1 0
         1 0 1 0 1
         0 1 0 1 0 1
    */
    public static void main(String[] args) {
        int num = 0;
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(num);
                if (num == 0) {
                    num = 1;
                } else {
                    num = 0;
                }
            }
        System.out.println();
        }
    }

}


package com.gaurav.logic_builder.StarPatterns;

public class Star2 {
//Pattern :
    /*
     * * * * *
     * * * * *
     * * * * *
     * * * * *
     * * * * *
     */


    public static void main(String[] args) {
        int n = 5;
        for (int i = 0; i < n; i++) {  // Represent Column (How many columns wulk
            for (int j = 0; j < n; j++){
                System.out.print("* ");
        }
        System.out.println("");
    }
}}


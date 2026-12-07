package com.nyx.looploop;

public class Test2 {
    public static void main(String[] args) {
         /*
             打印正三角形
                *
                **
                ***
                ****
                *****
             打印倒三角形
                *****
                ****
                ***
                **
                *
             限定：每次只能输出一个*
        */
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        for (int i = 1; i <= 5; i++) {
            for (int j = 5; j >= i; j--) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}

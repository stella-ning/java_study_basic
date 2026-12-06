package com.nyx.loopfor;

import java.util.Scanner;

public class ForDemo07 {
    public static void main(String[] args) {
        /* 描述
            牛牛开始学习数列啦。现在他想计算以下数列前n项的和：
            S(n) = 1 − 2 + 3 − 4 + ⋯

            示例1：
            输入：4
            说明：S(4) = 1 – 2 + 3 – 4 = -2
            输出：-2
        */
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个数字");
        int n = sc.nextInt();
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            System.out.println(i);
            if(i %2 == 0){
                sum -= i;
                System.out.println("偶数"+sum);
            }else {

                sum += i;
                System.out.println("奇数"+sum);
            }
        }
        System.out.println(sum);

    }
}

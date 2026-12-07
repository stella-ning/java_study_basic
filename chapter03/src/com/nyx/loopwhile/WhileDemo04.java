package com.nyx.loopwhile;

import java.util.Scanner;

public class WhileDemo04 {
    public static void main(String[] args) {
         /*
          描述
            给定一个整数n，请计算其所有数位之和。若n为负数，请先取其绝对值。
            示例1
            输入：12
            说明：1 + 2 = 3
            输出：3
            示例2
            输入：-305
            说明：获取绝对值305，再求和3 + 0 + 5 = 8
            输出：8

        */
        // 1. 键盘录入一个整数
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个数字");
        int number = sc.nextInt();
        // 2.获取number的绝对值
        if(number < 0) {
            number = -number;
        }

        // 3. 定义求和变量
        int sum = 0;
        // 4. 利用循环获取number上的每一位数字
        // 305:
        //   个位： number % 10
        //   去掉个位： number / 10  --- 30
        //   个位： number % 10   0
        //   去掉个位： number / 10  --- 3
        //   个位： number % 10   3
        //   去掉个位： number / 10  --- 0
        while (number != 0) {
            sum += number % 10;
            number /= 10;
        }
        System.out.println(sum);
    }
}

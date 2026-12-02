package com.nyx.variable;

import java.util.Scanner;

public class VariableDemo06 {
    public static void main(String[] args) {
         /*

            键盘录入：
                第一步：找到Scanner 这个打工人
                第二步：让Scanner干活

         */
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个整数");
        int num = sc.nextInt();
        System.out.println(num);
        System.out.println("请输入一个浮点数");
        double weight = sc.nextDouble();
        System.out.println(weight);
        System.out.println("请输入一个字符串");
        String str = sc.next();
        System.out.println(str);
    }
}

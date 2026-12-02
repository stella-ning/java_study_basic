package com.nyx.variable;

import java.util.Scanner;

public class VariableDemo07 {
    public static void main(String[] args) {
       /*
            定义两个整数类型的变量num1和num2，键盘录入数据分别为两个变量赋值。
            求两个数的和并进行打印。
       */
        Scanner sc = new Scanner(System.in);
        System.out.println("请键盘一个整数");
        int num1 = sc.nextInt();
        System.out.println(num1);
        System.out.println("请键盘一个整数");
        int num2 = sc.nextInt();
        System.out.println(num2);
        int result = num1 + num2;
        System.out.println(result);
//        System.out.println(5.0/2); //2.5
//        System.out.println(5/2); // 2

    }
}

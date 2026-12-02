package com.nyx.operator;

public class OperatorDemo01 {
    public static void main(String[] args) {
         /*
            算数运算符：+ - * / %

            整数计算、小数计算
        */
        // 1. 整数计算
        // 细节：整数相除结果还是整数，就是商
        //     其他运算跟数学中是一模一样的
        int num1 = 5;
        int num2 = 2;
        System.out.println(num1 + num2); //7
        System.out.println(num1 - num2); //3
        System.out.println(num1 * num2); //10
        System.out.println(num1/num2); // 2
        System.out.println(num1%num2); // 1
        System.out.println("-------------------------");

        // 2.小数计算
        // 细节：
        //     小数直接参与计算，结果有可能不精确的
        double num3 = 1.1;
        double num4 = 1.01;
        System.out.println(num3 + num4);
        System.out.println(num3 - num4);
        System.out.println(num3 * num4);
        System.out.println(num3 / num4);
        System.out.println(num3 % num4);



    }
}

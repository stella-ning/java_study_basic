package com.nyx.operator;

import java.util.Scanner;

public class OperatorDemo11 {
    public static void main(String[] args) {
        //练习2：键盘录入一个整数，判断这个数字是否不在1~10之间
        Scanner sc = new Scanner(System.in);
        System.out.println("键盘录入一个整数");
        int num = sc.nextInt();
        boolean result = num < 1 || num > 10;
        System.out.println(result);
    }
}

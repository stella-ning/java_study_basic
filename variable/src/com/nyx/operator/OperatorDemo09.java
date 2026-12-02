package com.nyx.operator;

import java.util.Scanner;

public class OperatorDemo09 {
    public static void main(String[] args) {
        // 练习2：键盘录入一个3位数，判断是否能被3整除
        Scanner sc = new Scanner(System.in);
        System.out.println("请键盘录入一个3位数");
        int num1 = sc.nextInt();
        if(num1 % 3 == 0){
            System.out.println("可以被3整除");
        }else{
            System.out.println("不可以被3整除");
        }

    }
}

package com.nyx.operator;

import java.util.Scanner;

public class OperatorDemo02 {
    public static void main(String[] args) {
        /*
            需求：键盘录入一个三位数，将其拆分为个位、十位、百位后，打印在控制台
        */
        Scanner sc = new Scanner(System.in);
        System.out.println("请在键盘录入一个三位数");
        int num1 = sc.nextInt();
        int ge = num1 % 10;
        System.out.println("个位数是:"+ge);
        int shi = num1 / 10 %10;
        System.out.println("十位数是："+shi);
        int bai = num1 / 100 % 10;
        System.out.println("百位数是："+ bai);
        System.out.println(num1/100);



    }
}

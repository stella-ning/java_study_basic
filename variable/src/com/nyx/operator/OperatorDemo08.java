package com.nyx.operator;

import java.util.Scanner;

public class OperatorDemo08 {
    public static void main(String[] args) {
        /*
          练习1：键盘录入你和你好基友的身高，比一比谁更高？
        */
        Scanner scanner = new Scanner(System.in);
        System.out.println("请键盘录入你的身高");
        double myHeight = scanner.nextDouble();
        System.out.println("请键盘录入你好友的身高");
        double friendHeight = scanner.nextDouble();

        // 2.比较
        boolean flag = (myHeight >= friendHeight);
        System.out.println(flag);
    }

}

package com.nyx.ifdemo;

import java.util.Scanner;

public class IfDemo08 {
    public static void main(String[] args) {
         /*
               键盘录入任意三个大于0的小数，判断这三个数值构成什么类型的三角形？
               需要判断的类型如下：
                等边、等腰、直角、普通、无效
                三角形的构成条件：任意两边之和大于第三边
                a + b > c && a + c > b && b + c > a
              细节1：
                   现实的生活经验，有可能跟代码是相反的，我们要梳理好其中的逻辑
              细节2：
                    if的第三种格式下，存在多个判断的范围如果有重叠
                  等边 < 等腰
                  A 范围 < B范围
                  记得：小范围写在上面，大范围写在下面

         */

        // 1. 定义三个数
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        int c = scanner.nextInt();
        // 判断三角形的构成条件：任意两边之和大于第三边
        if(a + b > c && a + c > b && b + c > a){
            if(a == b && b == c){
                System.out.println("等边");
            }else if(a ==b || b == c || c == a){
                System.out.println("等腰");
            }else if(a*a + b*b == c*c || a*a + c*c == b*b || c*c + b*b == a*a){
                System.out.println("直角");
            }else{
                System.out.println("普通");
            }
        }else{
            System.out.println("无效");
        }
    }
}

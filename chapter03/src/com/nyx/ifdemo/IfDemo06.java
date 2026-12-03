package com.nyx.ifdemo;

import java.util.Scanner;

public class IfDemo06 {
    public static void main(String[] args) {
         /*
               需求：小明在每次订外卖都会在多家平台对比，看谁的优惠力度更大
                已知：
                    饱了么App：全场9折优惠
                    美单App：满30减10元
                请问1：
                    小明买了一吨烧烤50元，在哪家下单更划算
                请问2：
                    如果价格不确定，数据由键盘录入而来呢？

                 细节：
                     变量只在所属的大括号中是有效的
         */

        // 1. 定义一个数表示要花的钱
//        double price = 50;
        // 如果价格不确定
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入价格");
        double price = scanner.nextDouble();
        // 2. 计算跑了么需要支付的钱
        double price2 =  price * 0.9;
        // 3. 定义美单需要支付的钱
        double price3 = 0;
        if(price > 30) {
            price3 = price - 10;
        }else {
            price3 = price;
        }
        // 4. 判断哪个比较便宜
        if(price2 > price3) {
            System.out.println("美单app下单更划算");
        }else{
            System.out.println("饱了么App下单更划算");
        }

    }
}

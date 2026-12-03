package com.nyx.ifdemo;

import java.util.Scanner;

public class IfDemo07 {
    public static void main(String[] args) {
        /*
               需求：很多App都有不同的优惠券
               假设，现在有以下优惠券
                    全场商品满10减8
                    全场商品满50减30
                    全场商品满100减50
                    全场商品满200减90

                    会员卡：全场8折
                请问：会员卡和优惠券不能同时使用，最优惠的价格是多少？

         */
        // 1. 键盘录入一个数据表示商品价格
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个数字表示价格");
        double price = sc.nextDouble();
        // 2. 定义一个使用优惠券后的价格
        double discountPrice = 0;
        //3. 计算使用优惠券后的价格
        if(price > 0){
            if(price >= 10){
                discountPrice = price - 8;
            }else if(price >= 50){
                discountPrice = price - 30;
            }else if(price >= 100){
                discountPrice = price - 50;
            }else if(price >= 200){
                discountPrice = price - 90;
            }
        }else{
            System.out.println("价格无效");
        }
        // 4.定义VIP 价格
        double memberPrice = price * 0.8;

        //判断
        if(discountPrice > memberPrice){
            System.out.println("会员卡价格："+memberPrice);
        }else{
            System.out.println("优惠券后价格："+discountPrice);
        }
    }
}

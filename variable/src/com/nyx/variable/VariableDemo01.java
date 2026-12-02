package com.nyx.variable;

public class VariableDemo01 {
    public static void main(String[] args) {
        /* 微信余额：100元
        支付宝余额：10元
        银行卡余额：20元
        问题一：请问现在一共有多少钱？
        问题二：微信收了10元红包，又发了2元红包，余额多少？*/

        // 1. 声明一个变量存微信余额
        double weixin = 100;
        // 2. 声明一个变量存支付宝余额
        double zhifubao = 10;
        // 3. 声明一个变量存银行卡余额
        double bankCard = 20;
        // 4. 声明一个变量存总余额
        double total = weixin + zhifubao + bankCard;
        System.out.println("现在一共有：" + total + "元");
        // 5. 微信收到10元，在减2元，微信余额多少
        weixin = weixin + 10;
        weixin = weixin - 2;
        System.out.println("微信余额："+ weixin +'元');


    }
}

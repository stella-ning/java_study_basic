package com.nyx.variable;

public class VariableDemo05 {
    public static void main(String[] args) {
        // BMI = 体重 / 身高的平方

        // 1. 记录体重 （kg）
        double weight = 45;
        // 2. 记录身高 (米)
        double height = 1.55;
        // 计算BMI
        double bmi = weight / (height * height);
        System.out.println(bmi);


        // 扩展：
        // 计算出你当前的身高，在标准BMI下，最多是多少千克？
        double bmi2 = 23;
        double maxWeight = bmi2 * (height * height);
        System.out.println(maxWeight);
    }
}

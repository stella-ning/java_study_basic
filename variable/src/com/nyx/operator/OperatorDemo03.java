package com.nyx.operator;

public class OperatorDemo03 {
    public static void main(String[] args) {
        // 1. 定义变量记录秒数
        int seconds = 7242;
        // 2. 获取小时数
        int hours = seconds/3600;
        // 3. 获取分钟数
        int minutes = seconds % 3600 / 60;
        // 4. 获取秒数
        int  second = seconds % 3600 % 60;
        // 字符串拼接的形式打印数据
        // 2小时0分42秒
        System.out.println(hours + "小时" + minutes + "分" + second + "秒");
    }
}

package com.nyx.operator;

public class OperatorDemo05 {
    public static void main(String[] args) {
        /*  练习二：
        检查下面代码，程序运行的时候是否会报错，如果会，请说明错误原因*/
        short s1 = 100;
        short s2 = 200;
        // 修改方案1：
        //      300 ：二进制 00000000 00000000 00000001 00101100
        //      强制转换byte: 00101100(44)
        byte b = (byte) ( s1 + s2);
        System.out.println(b); // 44
        // 修改方案2：
        int result = s1+s2;
        System.out.println(result); // 300
    }
}

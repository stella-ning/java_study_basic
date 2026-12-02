package com.nyx.variable;

public class VariableDemo04 {
    public static void main(String[] args) {
        /*
            定义8种数据类型的变量：

            整数类型：byte、short、int、long
            浮点数类型：float、double
            字符类型：char
            布尔类型：boolean
            变量的定义格式：
                   数据类型 变量名 = 数据值;
        */

        // 1. 定义byte类型的变量
        byte b = 127;
        System.out.println(b);
        // 2.定义short类型的变量
        short s = 32767;
        System.out.println(s);
        // 3. 定义int类型的变量
        int i = 214;
        System.out.println(i);
        // 4. 定义long类型的变量
        long l = 2147483647L;
        System.out.println(l);
        // 5. 浮点数类型：float、double
        float f = 11.2F;
        System.out.println(f);
        double d = 1.2;
        System.out.println(d);
        // 6. 字符类型：char
        char c = 'a';
        System.out.println(c);
        // 7. 布尔类型：boolean
        boolean bool = true;

        System.out.println(bool);
    }
}

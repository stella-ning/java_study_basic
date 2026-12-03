package com.nyx.ifdemo;

import java.util.Scanner;

public class IfDemo02 {
    public static void main(String[] args) {
        /*
                需求：初始最大生命200，受到X点伤害，技能恢复Y点血，X和Y由键盘录入而来
                假设，游戏人物不会死亡，最少1点血
                问：最终游戏人物血量是多少？
        */
        // 1.定义变量存游戏人物的生命值
        int hp = 200;
        // 2. 键盘录入一个值，表示当前人物受到的伤害
        System.out.println("请输入当前人物受到的伤害");
        Scanner sc = new Scanner(System.in);
        int hurt = sc.nextInt();
        // 3. 计算当前血量
        hp = hp - hurt;
        //判断生命值是否小于1
        if(hp < 1){
            hp = 1;
        }
        // 4. 键盘录入一个值，表示当前人物恢复的生命值
        System.out.println("请输入人物恢复的生命值");
        int add = sc.nextInt();
        hp = hp + add;
        if(hp > 200){
            hp = 200;
        }
        System.out.println(hp);

    }
}

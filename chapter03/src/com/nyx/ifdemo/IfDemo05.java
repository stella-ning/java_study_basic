package com.nyx.ifdemo;

public class IfDemo05 {
    public static void main(String[] args) {
        /*
               需求：定义一个小数表示考试成绩
               判断学生的考试成绩，如果大于等于60分输出通过，否则不通过。
         */

        // 1. 定义一个小数表示成绩
        double score = 60.5;
        // 2. 判断成绩是否在合理的范围
        if (score >= 0 && score <= 100) {
            // 判断成绩否是通过
            if(score >= 60){
                System.out.println("通过");
            }else{
                System.out.println("不通过");
            }
        }else {
            System.out.println("成绩不合理");
        }
    }
}

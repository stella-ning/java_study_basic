package com.nyx.ifdemo;

public class IfDemo01 {
    public static void main(String[] args) {
        /*
                定义一个变量表示人的体温，对体温进行判断是否大于等于38度，如果超过打印语音警告

         */
        double bodyTemprature = 39.1;
        if(bodyTemprature >= 38){
            System.out.println("语音警告，当前体温已经超过了39.1度");
        }
    }
}

package com.user.controller;

public class Test {

    public static void main(String[] args) throws InterruptedException {
        int time = 1000 * 60 * 30;
        for (int i = 0; i < time; i++) {
            Thread.sleep(2000);
            System.out.println(i);
        }
    }
}

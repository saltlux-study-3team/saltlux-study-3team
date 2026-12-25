package com.ohgiraffers.level01.basic;

import java.util.Scanner;

public class Question01 {
    static void main() {

        Scanner sc = new Scanner(System.in);


        System.out.println("정수 하나를 입력하세요 : ");
        int num = sc.nextInt();

        if (num > 0) {
            System.out.println("양수다. ");
        }else {
            System.out.println("양수가 아니다 ");
        }





    }
}

package com.ohgiraffers.level01.basic;

import java.util.Scanner;

public class Question05 {
    static void main() {
        // 입력
        // 합()
        // 입력 받은 정수()
        // 까지 짝수()

        Scanner scanner = new Scanner(System.in);
        System.out.println("정수를 입력하세요 : ");
        int num = scanner.nextInt();

        int sum = 0;
        for (int i = 1; i <= num; i++) {
            if (i % 2 == 0) {
                sum += i;
            }


        }
        System.out.println( "1부터 " + num + "까지 짝수의 합 : " + sum);
    }
}
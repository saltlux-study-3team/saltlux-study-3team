package com.ohgiraffers.level01.basic;

import java.util.Scanner;

public class Question04 {
    static void main() {

        Scanner scanner = new Scanner(System.in);
        System.out.println("정수를 입력하세요 : ");
        int num = scanner.nextInt();

        int sum = 0;
        for (int i = 1; i <= num; i++) {
            sum += i;
        }

        System.out.println("1부터 " + num + "까지의 합 : "  + sum);
    }


    }


package com.ohgiraffers.level02.normal;

import java.util.Scanner;

public class Question01 {

    //정수() 입력()
    //() 홀수, 짝수인지 확인
    //반드시 1~10사이의 정수 출력 아닐시 문구 출력
    static void main() {

        Scanner sc = new Scanner(System.in);
        System.out.println("정수를 입력하세요 : ");
        int num = sc.nextInt();

        if (num < 1 || num > 10) {
            System.out.println("반드시 1~10 사이의 정수를 입력해야 합니다. ");

        }else if (num % 2 == 0){
        System.out.println("짝수");
        }else{
            System.out.println("홀수");
        }


    }


}

package day02;

import java.util.Scanner;

/**
 * @author Jackson_kcw
 * @Time 2026-12-04  13:26
 */
public class number_Of1 {
    public static void main(String[] args) {
        number_Of1 half=new number_Of1();
        Scanner in=new Scanner(System.in);
        int a=in.nextInt();
        System.out.println(half.hammingWeight(a));

    }


    public int hammingWeight(int n){
        int count = 0;
        while(n!=0){
            n=n&(n-1);
            count++;
        }
        return count;
    }
}

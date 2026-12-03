package day02;

import java.util.Scanner;

/**
 * @author Jackson_kcw
 * @Time 2026-12-03  13:48
 */
public class halfSearch {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("input the length of the array please:");
        int length =scanner.nextInt();
        int[] arrs=new int[length];
        System.out.printf("输入数组元素从小到大");
        for(int i=0;i<length;i++){
            arrs[i]=scanner.nextInt();
        }
        System.out.println("input the element to be searched:");
        int target = scanner.nextInt();
        halfSearch hs=new halfSearch();
       int result= hs.search(arrs,target);
        System.out.println(result);

    }
    public int search(int[] nums, int target) {
    int left = 0, right = nums.length - 1;
    while(left <= right) {
        int mid=(left+right)/2;
        if(nums[mid] == target) {
            return mid;
        }
        else if(nums[mid] > target) {
            right = mid - 1;
        }
        else if(nums[mid] < target) {
            left = mid + 1;
        }
    }
    return -1;
    }
}

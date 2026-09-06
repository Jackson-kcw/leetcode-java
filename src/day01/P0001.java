package day01;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
/**
 * @author Jackson_kcw
 * @Time 2026-09-06  17:47
 */

public class P0001 {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        int n=scanner.nextInt();
        int []nums=new int[n];

        for(int i=0;i<n;i++){
            nums[i]=scanner.nextInt();
        }

        int target=scanner.nextInt();
        int []result=twoSum(nums,target);
        System.out.println(Arrays.toString(result));

    }

    public static int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map=new HashMap<>();

        for(int i=0;i<nums.length;i++){
            int flag=target-nums[i];
            if(map.containsKey(flag)){
                return new int[]{map.get(flag),i};
            }
            map.put(nums[i],i);
        }
        throw new IllegalArgumentException("No two sum solution");
    }


}

package day02;

/**
 * @author Jackson_kcw
 * @Time 2026-12-04  15:56
 */
public class Array_Square {
    public int[] sortedSquares(int[] nums) {
        for(int i=0;i<nums.length;i++){
            nums[i]=nums[i]*nums[i];

        }
        for(int i=0;i<nums.length;i++)
            for(int j=i+1;j<nums.length;j++)
            {
                if(nums[i]>nums[j]){
                    int k=nums[i];
                    nums[i]=nums[j];
                    nums[j]=k;
                }
            }

        return nums;
    }
}

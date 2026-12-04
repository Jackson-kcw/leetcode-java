package day02;
// Leetcode 27. 移除元素
/**
 * @author Jackson_kcw
 * @Time 2026-12-04  14:49
 */
public class MoveData {
    public int removeElement(int[] nums, int val) {
        int k=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]!=val){
                nums[k]=nums[i];
                k++;
            }
        }
        return k;
    }
}

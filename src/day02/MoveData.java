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

    public int removeElement2(int[] nums, int val) {
        int size=nums.length;
        for(int i=0;i<size;i++){
            if(nums[i]==val){
                for(int j=i+1;j<size;j++){
                    nums[j-1]=nums[j];

                }
                i--;
                size--;
            }
        }
        return size;
    }
}

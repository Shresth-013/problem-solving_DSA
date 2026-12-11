class Solution {
    public void moveZeroes(int[] nums) {
        int lastNonZeroIdx = -1;

        int arrlen = nums.length;

        for(int curridx =0; curridx < arrlen; ++curridx){
            if(nums[curridx] != 0){
                lastNonZeroIdx++;

                int temp = nums[lastNonZeroIdx];
                nums[lastNonZeroIdx] = nums[curridx];
                nums[curridx] = temp;
            }
        }
        

    }
}
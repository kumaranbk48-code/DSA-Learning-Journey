class Solution {
    public int[] rearrangeArray(int[] nums) {
        int[] res = new int[nums.length];
        int pos = 0;
        int neg = 0;
        for( int i = 0; i < nums.length; i++){
            if(nums[i] > 0){
                res[2 * pos] = nums[i];
                pos++;
            }
            else{
                res[2 * neg + 1] = nums[i];
                neg++;
            }
        }
        return res;
    }
}

// Time complexity = O(n)
// Space complexity = O(n)
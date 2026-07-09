class Solution {
    public int majorityElement(int[] nums) {
        int n = nums.length;
        for(int m : nums) {
            int count = 0;
            for(int i : nums) {
                if(i == m) {
                    count++;   
                }
            }
            if(count > n/2) {
                return m;
            }
        }
        return -1;
    }
}
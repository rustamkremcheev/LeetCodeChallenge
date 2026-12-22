class Solution {
    public int removeElement(int[] nums, int val) {
        if (nums.length < 1) return 0;
        int k = 0;
        int slow = 0, fast = 0;
        while (fast < nums.length) {
            // f  
            //[4, 1, 4, 3]
            //[0, 1, 2, 2, 3, 0, 4, 2]
            //    f
            //[3, 2, 2, 3]
            // s                
            if (nums[fast] != val) {
                nums[slow] = nums[fast];
                slow++;
                k++;
                //fast++;
            } //else {
                //fast++;
                //nums[slow] = nums[fast];
            //} 
            fast++;  
        } 
        return k;
    }
}
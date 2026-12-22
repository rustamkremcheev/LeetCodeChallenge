class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        if (nums2.length > 0) {
            int p1 = m-1, p2 = n-1;   
            int k = n+m-1;           
            while (p2 >= 0) {
            //           +     k
            // 1 -> [1,2,3,0,0,0] 3
            // 2 -> [2,5,6] 2
            //           +            
                if (p1 >= 0 && nums1[p1] > nums2[p2]) {
                    nums1[k] = nums1[p1];
                    p1--;                                
                } else {
                    nums1[k] = nums2[p2];
                    p2--;                    
                }  
                k--;
            }
        }              
    }
}
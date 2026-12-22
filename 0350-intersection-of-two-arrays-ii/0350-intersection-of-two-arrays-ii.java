class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        int p1 = 0, p2 = 0;
        ArrayList<Integer> l = new ArrayList<>();
        Arrays.sort(nums1);
        Arrays.sort(nums2);
        while (p1 < nums1.length && p2 < nums2.length) {
             //nums1 = [*4,9,5] 
             //nums2 = [*9,4,9,8,4]
            if (nums1[p1] < nums2[p2]) {
                p1++;
            } else if (nums1[p1] > nums2[p2]) {
                p2++;
            } else {
                l.add(nums1[p1]);
                p1++;
                p2++;
            }
        }
        return l.stream().mapToInt(Integer::intValue).toArray();
    }
}
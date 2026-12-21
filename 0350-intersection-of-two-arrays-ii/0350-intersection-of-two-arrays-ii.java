class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        //hashmap use krenge jisse freq store kr paye
        HashMap<Integer,Integer> map  =new HashMap<>();
        // Count frequency of first array
        for(int i = 0; i < nums1.length; i++) {
            map.put(nums1[i], map.getOrDefault(nums1[i], 0) + 1);
        }
        ArrayList<Integer> list = new ArrayList<>();
        // Find common elements
        for(int i = 0; i < nums2.length; i++) {
            if(map.getOrDefault(nums2[i], 0) > 0) {
                list.add(nums2[i]);
                map.put(nums2[i], map.get(nums2[i]) - 1);
            }
        }
        // Convert list into array
        int[] ans = new int[list.size()];
        for(int i = 0; i < list.size(); i++) {
            ans[i] = list.get(i);
        }
        return ans;
    }
}
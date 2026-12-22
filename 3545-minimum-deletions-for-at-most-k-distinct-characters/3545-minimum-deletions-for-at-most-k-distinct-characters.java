class Solution {
    public int minDeletion(String s, int k) {

        int[] freq = new int[26];

        for(int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }

        int count = 0;

        for(int i = 0; i < 26; i++) {
            if(freq[i] > 0) {
                count++;
            }
        }

        if(count <= k) {
            return 0;
        }

        Arrays.sort(freq);

        int deletions = 0;
        int remove = count - k;

        // Skip zero frequencies
        for(int i = 26 - count; i < 26 - count + remove; i++) {
            deletions += freq[i];
        }

        return deletions;
    }
}
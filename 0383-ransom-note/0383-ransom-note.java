class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        // frequency store krenge
        int freq[] = new int[26];
        // magazine k character traverse krenge phhle
        for(int i =0;i<magazine.length();i++){
            char ch = magazine.charAt(i);
            freq[ch -'a']++;
        }
        // ab check krenge ki ransomNote k character  magazine m avaliable h ki nhi
        for(int i =0;i<ransomNote.length();i++){
            char ch  = ransomNote.charAt(i);
            // agr 0 hue too available nhi h matlb false
           if (freq[ch - 'a']==0){
                return false;
            }
            // agr 0 nhi hue tooo decrease krenge usko
            freq[ch -'a']--;
        }
        return true;
    }
}
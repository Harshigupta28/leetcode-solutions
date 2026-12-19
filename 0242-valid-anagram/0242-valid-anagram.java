class Solution {
    public boolean isAnagram(String s, String t) {
        // phle dono string ki length compare krenge
        if(s.length()!=t.length()){
            return false;
        }
        // frequency  k liye array
        int freq[] = new int[26];
        // phle s string k liye
        for(int i =0;i<s.length();i++){
            char ch = s.charAt(i);
            freq[ch -'a']++;
        }
        // ab t string k liye
        for(int i  =0;i<t.length();i++){
            char ch =t.charAt(i);
            freq[ch -'a']--;
        }
        for(int i =0;i<26;i++){
            if(freq[i]!=0){
                return false;
            }

        }
        return true;


    }
}
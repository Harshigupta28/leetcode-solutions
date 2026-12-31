class Solution {
    public boolean buddyStrings(String s, String goal) {
        if(s.length()!=goal.length()){
            return false;
        }

        int count =0;
        int first = -1;
        int second = -1;

        // freq pta kr rhe h ki dono string m kitne char different h
        for(int i =0;i<s.length();i++){
            if(s.charAt(i)!=goal.charAt(i)){
                count++;
                if(count ==1){
                    first = i;
                }else if(count ==2){
                    second = i;
                }
            }
        }
        
        // swap kia h
          if(count == 2) {
            return s.charAt(first) == goal.charAt(second) &&
            s.charAt(second) == goal.charAt(first);
        }
           if(count == 0) {
            int[] freq = new int[26];

            for(int i = 0; i < s.length(); i++) {
                freq[s.charAt(i) - 'a']++;

                if(freq[s.charAt(i) - 'a'] > 1) {
                    return true;
                }
            }
        }
        return false;
        
    }
}
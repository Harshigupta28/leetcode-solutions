class Solution {
    public int secondHighest(String s) {
        // string traverse krkr digit store krni hogi too hashmap use kr rhe h 
        HashMap <Integer, Integer> map = new HashMap<>();
        for(int i =0;i<s.length();i++){
            if(Character.isDigit(s.charAt(i))){
                int digit = s.charAt(i) - '0';
                map.put(digit,1);
            }
        }
        // ab 2nd largest find krna h
        int count =0;
        for(int i =9;i>=0;i--){
            if(map.containsKey(i)){
                count++;
                if(count==2){
                    return i;
                }
            }
        }
        return -1;

        
    }
}
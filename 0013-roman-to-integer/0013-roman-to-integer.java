class Solution {
    public int romanToInt(String s) {
        int ans = 0;
        // traverse 
        for(int i = 0; i < s.length(); i++) {
            int value = 0;
            if(s.charAt(i) == 'I') value = 1;
            else if(s.charAt(i) == 'V') value = 5;
            else if(s.charAt(i) == 'X') value = 10;
            else if(s.charAt(i) == 'L') value = 50;
            else if(s.charAt(i) == 'C') value = 100;
            else if(s.charAt(i) == 'D') value = 500;
            else if(s.charAt(i) == 'M') value = 1000;
            if(i < s.length() - 1 && value < getValue(s.charAt(i + 1))) {
            ans = ans - value;
            } else {
            ans = ans + value;
            }
        } return ans;

    }
    public int getValue(char ch) {
        if(ch == 'I') return 1;
        else if(ch == 'V') return 5;
        else if(ch == 'X') return 10;
        else if(ch == 'L') return 50;
        else if(ch == 'C') return 100;
        else if(ch == 'D') return 500;
        else return 1000;
    }
}
class Solution {
    public int bulbSwitch(int n) {
        //count  on bulb
        int count = 0;
        //check kr rha h perfct sq
        for(int i = 1; i * i <= n; i++) {
            count++;
        }
        return count;
    }
}
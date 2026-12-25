class Solution {
    public int flipLights(int n, int presses) {
        // agr ek bhi button press nhi kia
        if(presses == 0) {
            return 1;
        }
        //agr bss ek button h too  2 arrangemnt  ho skti h
        if(n == 1) {
            return 2;
        }
        if(n == 2) {
            if(presses == 1) {
                return 3;
            }
            return 4;
        }
        if(presses == 1) {
            return 4;
        }
        if(presses == 2) {
            return 7;
        }
        return 8;
    }
}
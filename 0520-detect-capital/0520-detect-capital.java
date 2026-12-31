class Solution {
    public boolean detectCapitalUse(String word) {
        // condition 1
        if(word.equals(word.toUpperCase())) {
            return true;
        }
        // condition 2
        else if(word.equals(word.toLowerCase())) {
            return true;
        }
        //condition 3
        else if(Character.isUpperCase(word.charAt(0)) &&
                word.substring(1).equals(word.substring(1).toLowerCase())) {
            return true;
        }

        return false;
    }
}
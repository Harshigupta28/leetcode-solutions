class Solution {
    public boolean isPrefixString(String s, String[] words) {
        // ek khali string banate h
        String  result = "";
        for(int i =0;i<words.length;i++){
            result = result + words[i];
            if(result.equals(s)){
                return true;
            }

        }
        return false;
        
    }
}
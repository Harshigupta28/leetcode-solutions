class Solution {
    public String reverseWords(String s) {
        // string ko word m divide kro
        String[] words =s.split(" ");
        String ans = "";
        // eek ek word traverse krte h
        for(int i =0;i<words.length;i++){
            // current word isme store krna
            String word = words[i];
            // agr isme reverse 
            for(int j = word.length()-1;j>=0;j--){
                ans +=word.charAt(j);
            }
            if(i<words.length-1){
                ans +=" ";
            }

        }
        return ans;
        
    }
}
class Solution {
    public String resultingString(String s) {
        StringBuilder stack = new StringBuilder();
        for(int i =0;i<s.length();i++){ char current = s.charAt(i);
            // Agar stack empty hai toh character add kar do
            if (stack.length() == 0) {
                stack.append(current);
            }
            else {
                // Stack ke top wala character nikalo
                char top = stack.charAt(stack.length() - 1);
                // Dono characters ka ASCII difference nikalo
                int diff = Math.abs(current - top);
                // Check karo ki characters consecutive hain ya nahi
                // Difference 1 means normal consecutive characters
                // Difference 25 means a and z
                if (diff == 1 || diff == 25) {
                    // Consecutive hain toh stack ka top remove karo
                    stack.deleteCharAt(stack.length() - 1);
                }
                else {
                    // Consecutive nahi hain toh current character add karo
                    stack.append(current);
                }
            }
        } return stack.toString();
    }
}
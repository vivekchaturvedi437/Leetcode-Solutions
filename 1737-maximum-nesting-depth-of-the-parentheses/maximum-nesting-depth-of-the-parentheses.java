class Solution {
    public int maxDepth(String s) {
        
        StringBuilder result = new StringBuilder();

        int finalDepth = 0;
        int currentDepth = 0;

        for(int i=0; i<s.length(); i++){

            if(s.charAt(i) == '('){
                currentDepth++;
            }
            else {
                if(s.charAt(i) == ')'){
                    currentDepth--;
                }
            }
            finalDepth = Math.max(finalDepth, currentDepth);
        }
        return finalDepth;
    }
}
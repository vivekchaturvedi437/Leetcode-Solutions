class Solution {
    public boolean rotateString(String s, String goal) {

        if (s.length() != goal.length()) return false;

        int count = 0;

        while (count++ < s.length()) {

            char temp = s.charAt(0);

            s = s.substring(1) + temp;

            if (s.equals(goal)) return true;
        }

        return false;
    }
}
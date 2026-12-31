class Solution {
    public int beautySum(String s) {

        int totalBeauty = 0;
        int n = s.length();

        for (int i = 0; i < n; i++) {
            int[] freq = new int[26];

            for (int j = i; j < n; j++) {

                freq[s.charAt(j) - 'a']++;

                int minFreq = j - i + 1;
                int maxFreq = 0;

                for (int f : freq) {
                    if (f > 0) {
                        minFreq = Math.min(minFreq, f);
                        maxFreq = Math.max(maxFreq, f);
                    }
                }
                totalBeauty += maxFreq - minFreq;
            }
        }
        return totalBeauty;
    }
}
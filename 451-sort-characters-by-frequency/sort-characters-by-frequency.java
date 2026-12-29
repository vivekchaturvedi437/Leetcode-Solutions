class Solution {
    public String frequencySort(String s) {

        HashMap<Character, Integer> map = new HashMap<>();

        for (char ch : s.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        Character[] arr = map.keySet().toArray(new Character[0]);

        Arrays.sort(arr, (a, b) -> {
            return Integer.compare(map.get(b), map.get(a));
        });

        StringBuilder ans = new StringBuilder();

        for (char ch : arr) {
            for (int i = 0; i < map.get(ch); i++) {
                ans.append(ch);
            }
        }

        return ans.toString();
    }
}
class Solution {
    public int minDeletion(String s, int k) {
        int[] counts = new int[26];
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            counts[c - 'a']++;
        }
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < counts.length; i++) {
            if (counts[i] == 0) {
                continue;
            }
            list.add(counts[i]);
        }
        Collections.sort(list);
        int result = 0;
        for (int i = 0; i < (list.size() - k); i++) {
            result = result + list.get(i);
        }
        return result;
    }
}
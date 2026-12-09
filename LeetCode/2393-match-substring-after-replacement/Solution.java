class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int m = s.length();
        int n = sub.length();
        Map<Character, Set<Character>> map = new HashMap<>();
        for (char[] mapping : mappings) {
            char key = mapping[0];
            char val = mapping[1];
            map.putIfAbsent(key, new HashSet<>());
            map.get(key).add(val);
        }
        for (int i = 0; i <= m - n; i++) {
            boolean found = true;
            for (int j = 0; j < n; j++) {
                char c1 = s.charAt(i + j);
                char c2 = sub.charAt(j);
                if (c1 != c2) {
                    if (!map.containsKey(c2) || !map.get(c2).contains(c1)) {
                        found = false;
                        break;
                    }
                }
            }
            if (found) {
                return true;
            }
        }
        return false;
    }
}
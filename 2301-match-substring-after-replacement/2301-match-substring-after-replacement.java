class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int M = s.length(), N = sub.length();
        Map<Character, Set<Character>> lookup = new HashMap<>();
        for (int index = 0; index < mappings.length; ++index) {
            char from = mappings[index][0];
            char to = mappings[index][1];
            if (lookup.get(from) == null) {
                lookup.put(from, new HashSet<>());
            } 
            lookup.get(from).add(to);
        }
        
        
        for (int index = 0; index <= M - N; ++index) {
            int j = 0;
            boolean found = true;

            while (j < N) {
                char oldChar = sub.charAt(j);
                char cmpChar = s.charAt(index + j);

                if (oldChar != cmpChar && !lookup.getOrDefault(oldChar, Collections.emptySet()).contains(cmpChar)) {
                    found = false;
                    break;
                }
                j++;
            }
            if (found) return found;
        }
        return false;
    }
}
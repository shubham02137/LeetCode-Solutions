class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = s.length();
        int m = sub.length();
        
        // canReplace[oldChar][newChar] = true if oldChar can be replaced with newChar
        boolean[][] canReplace = new boolean[128][128];
        
        // Every character can match itself without replacement
        for (int i = 0; i < 128; i++) {
            canReplace[i][i] = true;
        }
        
        // Record all allowed one-step replacements
        for (char[] map : mappings) {
            canReplace[map[0]][map[1]] = true;
        }
        
        // Check every possible starting index in s for a substring of length m
        for (int i = 0; i <= n - m; i++) {
            boolean match = true;
            for (int j = 0; j < m; j++) {
                char cSub = sub.charAt(j);
                char cS = s.charAt(i + j);
                
                if (!canReplace[cSub][cS]) {
                    match = false;
                    break;
                }
            }
            if (match) {
                return true;
            }
        }
        
        return false;
    }
}
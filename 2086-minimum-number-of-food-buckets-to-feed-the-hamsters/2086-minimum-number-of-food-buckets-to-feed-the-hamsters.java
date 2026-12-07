class Solution {
    public int minimumBuckets(String hamsters) {
        char[] arr = hamsters.toCharArray();
        int n = arr.length;
        int buckets = 0;

        for (int i = 0; i < n; i++) {
            if (arr[i] == 'H') {
                // 1. Already fed by a bucket placed to its left
                if (i > 0 && arr[i - 1] == 'B') {
                    continue;
                }
                
                // 2. Greedily place a bucket to the right to potentially feed i + 2
                if (i + 1 < n && arr[i + 1] == '.') {
                    arr[i + 1] = 'B';
                    buckets++;
                } 
                // 3. Otherwise, must place a bucket to the left
                else if (i > 0 && arr[i - 1] == '.') {
                    arr[i - 1] = 'B';
                    buckets++;
                } 
                // 4. Trapped hamster with no adjacent empty slot
                else {
                    return -1;
                }
            }
        }

        return buckets;
    }
}
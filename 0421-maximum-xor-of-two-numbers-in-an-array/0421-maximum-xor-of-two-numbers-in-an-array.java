class Solution {
    private static class TrieNode {
        TrieNode[] children = new TrieNode[2];
    }

    public int findMaximumXOR(int[] nums) {
        TrieNode root = new TrieNode();
        int maxXor = 0;

        for (int num : nums) {
            TrieNode curr = root;
            TrieNode best = root;
            int currentXor = 0;

            // Insert num and simultaneously query the opposite bit path (bits 30 down to 0)
            for (int bit = 30; bit >= 0; bit--) {
                int b = (num >>> bit) & 1;

                // Insert into Trie
                if (curr.children[b] == null) {
                    curr.children[b] = new TrieNode();
                }
                curr = curr.children[b];

                // Greedily pick opposite bit if available
                if (best != null) {
                    int opposite = b ^ 1;
                    if (best.children[opposite] != null) {
                        currentXor |= (1 << bit);
                        best = best.children[opposite];
                    } else {
                        best = best.children[b];
                    }
                }
            }

            // Note: on the very first element, best starts at root which now has num's bits,
            // so XORing with itself gives 0; once >= 2 numbers are in the trie, valid pairs are checked.
            if (nums.length > 1) {
                maxXor = Math.max(maxXor, currentXor);
            }
        }

        return maxXor;
    }
}
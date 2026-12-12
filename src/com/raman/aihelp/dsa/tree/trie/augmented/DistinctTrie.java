package com.raman.aihelp.dsa.tree.trie.augmented;

class DistinctTrie {

    private static class TrieNode {

        TrieNode[] children = new TrieNode[26];

        // TODO 1: Design the required counters.
        int prefixCount;
        boolean isEnd;
    }

    private final TrieNode root = new TrieNode();

    public void insert(String word) {
        if (word == null) {
            return;
        }

        // TODO 2: Determine whether this is
        // a new distinct word.
        if (countWordsEqualTo(word) > 0) {
            return;
        }

        // TODO 3: Update the appropriate counters.
        TrieNode curr = root;
        curr.prefixCount++;
        for (int i = 0; i < word.length(); i++) {
            int index = word.charAt(i) - 'a';
            if (curr.children[index] == null) {
                curr.children[index] = new TrieNode();
            }
            curr = curr.children[index];
            curr.prefixCount++;
        }
        curr.isEnd = true;
    }

    public int countWordsEqualTo(String word) {
        if (word == null) {
            return 0;
        }
        TrieNode node = findNode(word);
        return node != null && node.isEnd ? 1 : 0;
    }

    public int countWordsStartingWith(String prefix) {
        if (prefix == null) {
            return 0;
        }
        TrieNode node = findNode(prefix);
        return node == null ? 0 : node.prefixCount;
    }

    private TrieNode findNode(String word) {
        TrieNode curr = root;
        for (int i = 0; i < word.length(); i++) {
            int index = word.charAt(i) - 'a';
            if (curr.children[index] == null) {
                return null;
            }
            curr = curr.children[index];
        }
        return curr;
    }

    public boolean erase(String word) {
        if (word == null) {
            return false;
        }

        // TODO 4: Determine whether deletion
        // removes the final occurrence.
        TrieNode target = findNode(word);
        if (target == null || !target.isEnd) {
            return false;
        }

        // TODO 5: Maintain all invariants.
        TrieNode curr = root;
        curr.prefixCount--;
        for (int i = 0; i < word.length(); i++) {
            int index = word.charAt(i) - 'a';
            curr = curr.children[index];
            curr.prefixCount--;
        }
        curr.isEnd = false;
        return true;
    }

    public int countDistinct(String prefix) {
        // TODO 6: Answer in O(prefix.length()).
        return countWordsStartingWith(prefix);
    }

    public int countDistinctWords() {
        // TODO 7: Answer in O(1).
        return root.prefixCount;
    }
}
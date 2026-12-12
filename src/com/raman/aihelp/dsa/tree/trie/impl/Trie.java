package com.raman.aihelp.dsa.tree.trie.impl;

import java.util.ArrayList;
import java.util.List;

public class Trie {
    public final TrieNode root;

    public Trie() {
        root = new TrieNode();
    }

    public void insert(String word) {
        TrieNode curr = root;
        for (char ch : word.toCharArray()) {
            int index = ch - 'a';
            if (curr.children[index] == null) {
                curr.children[index] = new TrieNode();
            }
            curr = curr.children[index];
        }
        curr.isEndOfWord = true;
    }

    private TrieNode findNode(String str) {
        TrieNode curr = root;
        for (int s = 0; s < str.length(); s++) {
            int index = str.charAt(s) - 'a';
            if (curr.children[index] == null) {
                return null;
            }
            curr = curr.children[index];
        }
        return curr;
    }

    public boolean search(String word) {
        TrieNode node = findNode(word);
        return node != null && node.isEndOfWord;
    }

    public boolean startsWith(String prefix) {
        TrieNode node = findNode(prefix);
        return node != null;
    }

    /**
     * Deletes a word from the Trie if it exists.
     * Returns true if the word was found and deleted, false otherwise.
     */
    public boolean delete(String word) {
        if (!search(word)) {
            return false;
        }
        deleteHelper(root, word, 0);
        return true;
    }

    private boolean deleteHelper(TrieNode curr, String word, int depth) {
        if (depth == word.length()) {
            curr.isEndOfWord = false;
            return isEmpty(curr);
        }

        int index = word.charAt(depth) - 'a';
        TrieNode child = curr.children[index];

        boolean shouldDeleteChild = deleteHelper(child, word, depth + 1);

        if (shouldDeleteChild) {
            curr.children[index] = null;
            return !curr.isEndOfWord && isEmpty(curr);
        }

        return false;
    }

    private boolean isEmpty(TrieNode node) {
        for (TrieNode child : node.children) {
            if (child != null) {
                return false;
            }
        }
        return true;
    }

    public List<String> getAllWords() {

        List<String> result = new ArrayList<>();

        dfs(root, new StringBuilder(), result);

        return result;
    }

    private void dfs(
            TrieNode node,
            StringBuilder path,
            List<String> result) {

        if (node.isEndOfWord) {
            result.add(path.toString());
        }

        for (int i = 0; i < 26; i++) {

            TrieNode child = node.children[i];

            if (child == null) {
                continue;
            }

            path.append((char) ('a' + i));

            dfs(child, path, result);

            path.deleteCharAt(path.length() - 1);
        }
    }

    public String longestCommonPrefix(String[] strs) {
        if (strs == null || strs.length == 0) {
            return "";
        }

        StringBuilder ans = new StringBuilder();
        TrieNode curr = root;

        while (curr != null && !curr.isEndOfWord) {
            int childCount = 0;
            int childIdx = -1;

            for (int i = 0; i < curr.children.length; i++) {
                if (curr.children[i] != null) {
                    childCount++;
                    childIdx = i;
                    if (childCount > 1) {
                        break; // Early exit: prefix splits here
                    }
                }
            }

            if (childCount != 1) {
                break; // 0 children = end of branch; > 1 children = divergence point
            }

            ans.append((char) ('a' + childIdx));
            curr = curr.children[childIdx];
        }

        return ans.toString();
    }

    public List<String> autocomplete(String prefix) {

        List<String> result = new ArrayList<>();

        TrieNode node = findNode(prefix);

        if (node == null) {
            return result;
        }

        dfs(node, new StringBuilder(prefix), result);

        return result;
    }
}

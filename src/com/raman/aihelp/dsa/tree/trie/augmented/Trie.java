package com.raman.aihelp.dsa.tree.trie.augmented;


import java.util.ArrayList;
import java.util.List;

public class Trie {
    public final TrieNode root;

    public Trie() {
        root = new TrieNode();
    }

    public void insert(String word) {
        TrieNode curr = root;
        curr.prefixCount++;
        for (char ch : word.toCharArray()) {
            int index = ch - 'a';
            if (curr.children[index] == null) {
                curr.children[index] = new TrieNode();
            }
            curr = curr.children[index];
            curr.prefixCount++;
        }
        curr.wordCount++;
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

    public int countWordsEqualTo(String word) {

        TrieNode node = findNode(word);

        return node == null ? 0 : node.wordCount;
    }


    public int countWordsStartingWith(String prefix) {

        TrieNode node = findNode(prefix);

        return node == null ? 0 : node.prefixCount;
    }

    public boolean search(String word) {
        return countWordsEqualTo(word) > 0;
    }

    public boolean startsWith(String prefix) {
        return countWordsStartingWith(prefix) > 0;
    }


    public boolean eraseIterative(String word) {

        if (countWordsEqualTo(word) == 0) {
            return false;
        }

        TrieNode curr = root;
        curr.prefixCount--;

        for (int i = 0; i < word.length(); i++) {

            int index = word.charAt(i) - 'a';

            TrieNode child = curr.children[index];

            child.prefixCount--;

            if (child.prefixCount == 0) {

                curr.children[index] = null;

                return true;
            }

            curr = child;
        }

        curr.wordCount--;

        return true;
    }

    public List<String> getAllWords() {

        List<String> result = new ArrayList<>();

        dfs(root, new StringBuilder(), result);

        return result;
    }

    public List<String> autocomplete(String prefix) {

        List<String> result = new ArrayList<>();

        TrieNode node = findNode(prefix);

        if (node == null || node.prefixCount == 0) {
            return result;
        }

        dfs(node, new StringBuilder(prefix), result);

        return result;
    }


    public String longestCommonPrefix(String[] strs) {
        if (strs == null || strs.length == 0) {
            return "";
        }

        int targetCount = strs.length;
        StringBuilder ans = new StringBuilder();
        TrieNode curr = root;

        while (curr != null) {
            int matchingIdx = -1;
            int matchingCount = 0;

            for (int i = 0; i < curr.children.length; i++) {
                TrieNode child = curr.children[i];
                if (child != null && child.prefixCount == targetCount) {
                    matchingIdx = i;
                    matchingCount++;
                    if (matchingCount > 1) {
                        break;
                    }
                }
            }

            if (matchingCount != 1) {
                break;
            }

            ans.append((char) ('a' + matchingIdx));
            curr = curr.children[matchingIdx];
        }

        return ans.toString();
    }


    private void dfs(
            TrieNode node,
            StringBuilder path,
            List<String> result) {

        if (node.wordCount > 0) {
            result.add(path.toString());
        }

        for (int i = 0; i < 26; i++) {

            TrieNode child = node.children[i];

            if (child == null || child.prefixCount == 0) {
                continue;
            }

            path.append((char) ('a' + i));

            dfs(child, path, result);

            path.deleteCharAt(path.length() - 1);
        }
    }

    public boolean erase(String word) {

        if (countWordsEqualTo(word) == 0) {
            return false;
        }

        eraseRecursive(root, word, 0);

        return true;
    }

    private boolean eraseRecursive(
            TrieNode node,
            String word,
            int depth) {

        node.prefixCount--;

        if (depth == word.length()) {

            node.wordCount--;

        } else {

            int index = word.charAt(depth) - 'a';

            boolean removeChild = eraseRecursive(
                    node.children[index],
                    word,
                    depth + 1
            );

            if (removeChild) {
                node.children[index] = null;
            }
        }

        return node.prefixCount == 0;
    }

}

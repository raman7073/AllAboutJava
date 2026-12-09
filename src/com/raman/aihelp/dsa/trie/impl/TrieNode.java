package com.raman.aihelp.dsa.trie.impl;

public class TrieNode {
    boolean isEndOfWord;
    TrieNode[] children;

    TrieNode() {
        children = new TrieNode[26];
        isEndOfWord = false;
    }
}

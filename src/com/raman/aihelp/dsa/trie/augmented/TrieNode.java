package com.raman.aihelp.dsa.trie.augmented;

class TrieNode {

    TrieNode[] children = new TrieNode[26];

    int prefixCount;
    int wordCount;
}
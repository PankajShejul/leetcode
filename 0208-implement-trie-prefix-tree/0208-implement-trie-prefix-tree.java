class Trie {
    class TrieNode {
        TrieNode[] children = new TrieNode[26];
        boolean endOfWord = false;
    }
    TrieNode root;
    public Trie() {
        root = new TrieNode();
    }
    
    public void insert(String word) {
        TrieNode node = root;
        for(char c:word.toCharArray()) {
            int index = c-'a';
            if(node.children[index]==null){
                 node.children[index]= new TrieNode();
            }
            node = node.children[index];
        }
        node.endOfWord = true;
    }
    
    public boolean search(String word) {
        TrieNode node = find(word);
        return node!=null && node.endOfWord;
    }

    public TrieNode find(String word) {
        TrieNode node = root;
        for(char c:word.toCharArray()) {
            int index = c-'a';
            if(node.children[index]==null) {
                return null;
            }
            node = node.children[index];
        }
        return node;
    }
    
    public boolean startsWith(String prefix) {
        return find(prefix)!=null;
    }
}

/**
 * Your Trie object will be instantiated and called as such:
 * Trie obj = new Trie();
 * obj.insert(word);
 * boolean param_2 = obj.search(word);
 * boolean param_3 = obj.startsWith(prefix);
 */
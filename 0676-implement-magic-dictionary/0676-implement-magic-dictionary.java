class MagicDictionary {
    class TrieNode {
        TrieNode[] children = new TrieNode[26];
        boolean isWord;
    }

    TrieNode root;

    public MagicDictionary() {
        root = new TrieNode();
    }
    
    public void buildDict(String[] dictionary) {
        for(String s:dictionary) {
            TrieNode node = root;
            for(char c:s.toCharArray()) {
                int index = c-'a';
                if(node.children[index]==null) {
                    node.children[index] = new TrieNode();
                }
                node = node.children[index];
            }
            node.isWord= true;
        }
    }
    
    public boolean search(String searchWord) {
        char[] arr = searchWord.toCharArray();
        for (int i=0;i<searchWord.length(); i++) {
            for (char c='a'; c<='z';c++) {
                if(arr[i]==c) continue;
                char temp = arr[i];
                arr[i]=c;
                if(helper(new String(arr), root)) return true;
                arr[i]= temp;
            }
        }
        return false;
    }

    public boolean helper(String s, TrieNode root) {
        TrieNode node = root;
        for(char c:s.toCharArray()) {
            int index = c-'a';
            if(node.children[index]==null) return false;
            node= node.children[index];
        }
        return node.isWord;
    } 
}

/**
 * Your MagicDictionary object will be instantiated and called as such:
 * MagicDictionary obj = new MagicDictionary();
 * obj.buildDict(dictionary);
 * boolean param_2 = obj.search(searchWord);
 */
class MapSum {
    class TrieNode {
        TrieNode[] children = new TrieNode[26];
        int sum = 0;
    }

    HashMap<String, Integer> map = new HashMap<>();
    TrieNode root = new TrieNode();

    public MapSum() {
        
    }
    
    public void insert(String key, int val) {
        int diff = val - map.getOrDefault(key, 0);
        TrieNode node = root;
        for(char c: key.toCharArray()) {
            c-='a';
            if(node.children[c]==null) node.children[c]=new TrieNode();
            node = node.children[c];
            node.sum+=diff;
        }
        map.put(key,val);
        
    }
    
    public int sum(String prefix) {
        TrieNode node = root;
        for(char c: prefix.toCharArray()) {
            c-= 'a';
            if(node.children[c]==null) return 0;
            node = node.children[c];
        }
        return node.sum;
    }
}

/**
 * Your MapSum object will be instantiated and called as such:
 * MapSum obj = new MapSum();
 * obj.insert(key,val);
 * int param_2 = obj.sum(prefix);
 */
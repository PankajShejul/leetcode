class Solution {
    class TrieNode {
        TrieNode[] children = new TrieNode[26];
        boolean eow;
    }

    TrieNode root;
    
    public String replaceWords(List<String> dictionary, String sentence) {
        root = new TrieNode();
        for(String word: dictionary) {
            insert(word);
        }

        StringBuilder result = new StringBuilder();
        String[] input = sentence.split(" ");
        for(String i: input) {
            result.append(search(i));
            result.append(" ");
        }
        return result.toString().trim();
    }

    public String search(String word) {
        TrieNode node = root;
        int j = 0;
        for(char c: word.toCharArray()) {
            int index = c - 'a';
            j++;
            if(node.children[index]==null) {
                return word;
            } else if(node.children[index].eow) {
                return word.substring(0,j);
            } else {
                node = node.children[index];
            }
        }

        return word;
    }

    public void insert(String word) {
        TrieNode node =root;
        for(char c:word.toCharArray()) {
            int index = c - 'a';
            if(node.children[index]==null) {
                node.children[index] = new TrieNode();
            }
            node = node.children[index];
        }
        node.eow = true;
    }
}
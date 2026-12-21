class Solution {
    public List<String> topKFrequent(String[] words, int k) {
        Map<String, Integer> map = new HashMap<>();
        for(String word: words) {
            map.put(word, map.getOrDefault(word, 0)+1);
        }
        List<Map.Entry<String, Integer>> l = new LinkedList<>();
        for(Map.Entry<String, Integer> e: map.entrySet()) {
            l.add(e);
        }

        Comparator<Map.Entry<String, Integer>> c = (e1, e2) -> {
            if(e1.getValue()!=e2.getValue()) return e2.getValue()-e1.getValue();
            return e1.getKey().compareTo(e2.getKey());
        };
        Collections.sort(l, c);
        List<String> ans = l.stream().sorted(c).map(e-> e.getKey()).limit(k).toList();
        return ans;
    }
}
class Solution {
    public String removeStars(String s) {
        ArrayDeque<Character> stack = new ArrayDeque<>();
        String result="";
        for(char c:s.toCharArray()) {
            if(c=='*') {
                stack.pop();
            } else {
                stack.push(c);
            }
        }

        while(!stack.isEmpty()) {
            result+=stack.pollLast();
        }
        return result;
    }
}
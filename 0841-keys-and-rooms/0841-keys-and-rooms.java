class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        Queue<Integer> queue = new LinkedList();
        queue.addAll(rooms.get(0));
        Set<Integer> visited = new HashSet<>();
        visited.add(0);

        while(!queue.isEmpty()) {
            int r = queue.poll();
            if(!visited.contains(r)) {
                List<Integer> roomKeys = rooms.get(r);
                queue.addAll(roomKeys);
                visited.add(r);
            }
        }
        return rooms.size()==visited.size();
    }
}
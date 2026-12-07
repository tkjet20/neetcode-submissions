class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        int[] indegrees = new int[numCourses];
        List<List<Integer>> adjList = new ArrayList<>();

        for(int i=0; i<numCourses; i++){
            adjList.add(new ArrayList<>());
        }

        for(int[] prereqArr : prerequisites){
            indegrees[prereqArr[0]]++;
            adjList.get(prereqArr[1]).add(prereqArr[0]);
        }

        int finished = 0;
        Queue<Integer> q = new LinkedList<>();

        for(int i=0; i<numCourses; i++){
            if(indegrees[i] == 0) q.add(i);
        }

        while(!q.isEmpty()){
            int node = q.poll();
            finished++;

            for(int neighbor : adjList.get(node)){
                indegrees[neighbor]--;
                if(indegrees[neighbor] == 0){
                    q.add(neighbor);
                }
            }
        }

        return numCourses == finished;
    }
}

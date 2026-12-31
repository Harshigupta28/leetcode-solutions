class Solution {
    public int findCenter(int[][] edges) {
        // check kr rhe h 1st node of 1st edge common
        if(edges[0][0]==edges[1][0]|| edges[0][0]==edges[1][1]){
            return edges[0][0];
        }return edges[0][1];
    }
}
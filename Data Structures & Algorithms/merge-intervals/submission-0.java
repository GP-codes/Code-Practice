class Solution {
    public int[][] merge(int[][] intervals) {

        Arrays.sort(intervals, (a,b) -> a[0] - b[0]);
        List<int[]> solutions = new ArrayList<>();
        solutions.add(intervals[0]);
        for(int i = 1; i < intervals.length; i++){
            int[] last = solutions.get(solutions.size() - 1);
            if(last[1] >= intervals[i][0]){
                last[1] = Math.max(last[1], intervals[i][1]);
            }
            else{
                solutions.add(new int[]{intervals[i][0], intervals[i][1]});
            }
        }

        int[][] solutionArray = solutions.toArray(new int[0][]);

        return solutionArray;
    }
}

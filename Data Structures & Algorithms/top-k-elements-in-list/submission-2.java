class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> count = new HashMap<>();

        for (int i = 0; i < nums.length; i++)
        {
            int members = nums[i];
            if(!count.containsKey(members))
            {
                count.put(members, 1);
            }

            else
            {
                int freq = count.get(members);
                count.put(members, freq+1);
            }
        }

        List<int[]> arr = new ArrayList<>();
        for(Map.Entry<Integer, Integer> entry: count.entrySet()){
            arr.add(new int[]{entry.getValue(), entry.getKey()});
        }

        arr.sort((a,b) -> b[0] - a[0]);

        int[] res = new int[k];
        for (int i = 0; i < k; i++){
            res[i] = arr.get(i)[1];
        }

        return res;




    }
}

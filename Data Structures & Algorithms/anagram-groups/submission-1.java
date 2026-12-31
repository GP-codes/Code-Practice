class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> count = new HashMap<>();

        for(int i = 0; i < strs.length; i++)
        {
            String s = strs[i];
            char[] chars = s.toCharArray();
            Arrays.sort(chars);

            String sortedkey = new String(chars);

            if(!count.containsKey(sortedkey)){
                count.put(sortedkey, new ArrayList<>());
            }

            count.get(sortedkey).add(s);
        }

        return new ArrayList<>(count.values());

    }
}

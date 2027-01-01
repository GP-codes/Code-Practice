class Solution {
    public int characterReplacement(String s, int k) {
        Map<Character, Integer> counter = new HashMap<>();
        int left = 0, maxfreq = 0;
        int result = 0;

        for(int right = 0; right < s.length(); right++){
            counter.put(s.charAt(right),counter.getOrDefault(s.charAt(right),0) + 1);
            maxfreq = Math.max(maxfreq, counter.get(s.charAt(right)));

            while((right - left + 1) - maxfreq > k){
                counter.put(s.charAt(left), counter.get(s.charAt(left)) - 1);
                left++;
            }

            result = Math.max(result, right - left + 1);
        }

        return result;
    }
}

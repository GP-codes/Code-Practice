class Solution {
    public int lengthOfLongestSubstring(String s) {
        Set<Character> chrSet = new HashSet<>();
        int l = 0;
        int maxLen = 0;

        for(int r = 0; r < s.length(); r++){
            while(chrSet.contains(s.charAt(r))){
                chrSet.remove(s.charAt(l));
                l++;
            }

            chrSet.add(s.charAt(r));
            maxLen = Math.max(maxLen, r - l + 1);
        }

        return maxLen;

    }
}

class Solution {
    public int lengthOfLongestSubstring(String s) {
        Deque<Character> checker = new ArrayDeque<>();
        int maxLen = 0;
        char[] chrArr = s.toCharArray();

        for (char c : chrArr){
            while(checker.contains(c)){
                checker.poll();

            }
            checker.addLast(c);
            maxLen = Math.max(maxLen, checker.size());
        }

        return maxLen;

    }
}

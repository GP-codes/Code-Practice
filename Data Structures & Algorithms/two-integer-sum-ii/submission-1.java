class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int front = 0;
        int back = numbers.length - 1;
        int sum = numbers[front] + numbers[back];
        while (sum != target)
        {
            sum = numbers[front] + numbers[back];
            
            if (sum == target)
            {
                return new int[]{front + 1, back +1};
            }

            else if (sum < target){
                front++;
            }
            else if (sum > target){
                back--;
            }
        }

        return new int[]{front+1, back+1};
    }
}

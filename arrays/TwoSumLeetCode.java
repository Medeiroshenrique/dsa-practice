class Solution {
    /**
     * Problem: Two Sum
     * Source: https://leetcode.com/problems/two-sum/
     *
     * Approach:
     *I'm using nested loops to check possible numbers in common into the array.
     * For each pair just check if their sum is equal to the target. If so,
     * return the indices of the first pair that satisfies this condition.
     *
     * Time Complexity: O(n²)
     * Space Complexity: O(1)
     */
    public int[] twoSum(int[] nums, int target) {
        for(int i = 0; i<nums.length; i++){//the first number's position
            for(int j= i + 1; j<nums.length; j++){//explores the possible partners for that first element
                if(nums[i] + nums[j] == target){
                    int[] indexesOfNumbersThatMeetTheTargetWhenSummedUp= {i, j};
                    return indexesOfNumbersThatMeetTheTargetWhenSummedUp;
                }
            }
        }
        return new int[0];
    }
}
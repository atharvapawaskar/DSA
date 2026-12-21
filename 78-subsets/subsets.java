class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        int n = nums.length;
        int totalMasks = 1<<n;

        List<List<Integer>> answer = new ArrayList<>();

        for(int mask =0;mask<totalMasks;mask++){

            List<Integer> current = new ArrayList<>();

            for(int index = 0; index<n;index++){
                if((mask & (1<<index)) != 0){
                    current.add(nums[index]);
                }
            }

            answer.add(current);
        }

        return answer;
    }
}
class Solution {

    private void generate(int start,int[] nums,List<Integer> current,List<List<Integer>> answer){

        answer.add(new ArrayList<>(current));

        for(int index = start;index<nums.length;index++){
            current.add(nums[index]);
            generate(index+1,nums,current,answer);
            current.remove(current.size()-1);
        }
    }
    public List<List<Integer>> subsets(int[] nums) {
        
        List<List<Integer>> answer = new ArrayList<>();
        List<Integer> current = new ArrayList<>();

        generate(0,nums,current,answer);
        return answer;
    }
}
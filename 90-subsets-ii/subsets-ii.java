class Solution {
    public void generate(int start,int[] nums,List<Integer> current,List<List<Integer>> answer){

        answer.add(new ArrayList<>(current));

        for(int index = start;index<nums.length;index++){
           
            if(index>start && nums[index] == nums[index-1]){
                continue;
            }
            current.add(nums[index]);
            generate(index+1,nums,current,answer);
            current.remove(current.size()-1);
            
        }
    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> answer = new ArrayList<>();
        boolean[] used = new boolean[nums.length];

        generate(0,nums,new ArrayList<>(),answer);

        return answer;
    }
}
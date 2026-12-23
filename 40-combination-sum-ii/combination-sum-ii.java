class Solution {

    private void backtrack(int start,int target,int[] candidates,List<Integer> current,List<List<Integer>> answer){
        
        if(target==0){
            answer.add(new ArrayList<>(current));
            return;
        }

        for(int index = start;index<candidates.length;index++){

            if(index>start && candidates[index] == candidates[index-1]){
                continue;
            }

            if(candidates[index] > target){
                break;
            }

            current.add(candidates[index]);
            backtrack(index+1,target-candidates[index],candidates,current,answer);
            current.remove(current.size()-1);

        }
    }
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        
        Arrays.sort(candidates);
        List<List<Integer>> answer = new ArrayList<>();
        List<Integer> current = new ArrayList<>();
        backtrack(0,target,candidates,current,answer);
        return answer;
    }
}
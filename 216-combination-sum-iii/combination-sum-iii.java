class Solution {
    private void backtrack(int start,int k,int n,List<Integer> current,List<List<Integer>> answer ){
        if(current.size() == k){
            if(n==0){
                answer.add(new ArrayList<>(current));
            }
            return;
        }
        for(int i = start;i<=9;i++){
            if(i>n){
                break;
            }
            current.add(i);
            backtrack(i+1,k,n-i,current,answer);
            current.remove(current.size()-1);
        }
    }
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> answer = new ArrayList<>();

        backtrack(1,k,n,new ArrayList<>(),answer);

        return answer;
    }
}
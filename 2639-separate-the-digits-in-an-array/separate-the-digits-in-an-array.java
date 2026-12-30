class Solution {
    public int[] separateDigits(int[] nums) {
        
        List<Integer> answer = new ArrayList<>();

        for(int num:nums){

            String str = String.valueOf(num);

            for(int i =0;i<str.length();i++){
                answer.add(str.charAt(i)-'0');
            }
        }
        int[] result = new int[answer.size()];

        for(int i=0;i<answer.size();i++){
            result[i] = answer.get(i);
        }
        return result;
    }
}
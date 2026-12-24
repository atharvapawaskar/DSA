class Solution {
    private void backtrack(int index,String digits,String[] mapping,StringBuilder current,List<String> answer){
        if(index == digits.length()){
            answer.add(current.toString());
            return;
        }

        String letters = mapping[digits.charAt(index)-'0'];

        for(char letter : letters.toCharArray()){
            current.append(letter);
            backtrack(index+1,digits,mapping,current,answer);
            current.deleteCharAt(current.length()-1);
        }
    }
    public List<String> letterCombinations(String digits) {
        if(digits.length() == 0){
            return new ArrayList<>();
        }

        String[] mapping = {"","", "abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
        List<String> answer = new ArrayList<>();
        StringBuilder current = new StringBuilder();
        backtrack(0,digits,mapping,current,answer);
        return answer;
    }
}
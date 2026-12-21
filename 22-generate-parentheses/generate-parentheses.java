class Solution {

    private void generate(int openCount,int closeCount,int n,StringBuilder current,List<String> answer){

        if(current.length() == 2*n){
            answer.add(current.toString());
            return;
        }

        if(openCount<n){
            current.append('(');
            generate(openCount+1,closeCount,n,current,answer);
            current.deleteCharAt(current.length()-1);
        }else{

        }

        if(closeCount<openCount){
            current.append(')');
            generate(openCount,closeCount+1,n,current,answer);
            current.deleteCharAt(current.length()-1);
        }else{

        }

    }
    public List<String> generateParenthesis(int n) {
        List<String> answer = new ArrayList<>();
        StringBuilder current = new StringBuilder();

        generate(0,0,n,current,answer);

        return answer;
    }
}
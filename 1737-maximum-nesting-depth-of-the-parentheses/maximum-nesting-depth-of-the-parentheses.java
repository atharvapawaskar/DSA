class Solution {
    public int maxDepth(String s) {
        int depth = 0;
        int deepest = 0;

        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);

            if(ch=='('){
                depth++;
                deepest = Math.max(deepest,depth);
            }else if (ch==')'){
                depth--;
            }
        }

        return deepest;
    }
}
class Solution {
    public String longestCommonPrefix(String[] strs) {
        if(strs.length==0){
            return "";
        }

        String first = strs[0];

        for(int index = 0; index<first.length();index++){
            for(int row = 1;row<strs.length;row++){
                if(index >= strs[row].length() || strs[row].charAt(index) != first.charAt(index)){
                    return first.substring(0,index);
                
            }
        }
    
    }
    return first;
    }
}
class Solution {
    public int beautySum(String s) {
        int n = s.length();
        int totalBeauty = 0;

        for(int i=0;i<n;i++){
            int[] freq = new int[26];

            for(int j =i;j<n;j++){
                freq[s.charAt(j) - 'a']++;

                int maxFreq = 0;
                int minFreq = j-i+1;

                for(int k : freq){
                    if(k>0){
                        maxFreq = Math.max(maxFreq,k);
                        minFreq = Math.min(minFreq,k);
                    }
                }

                totalBeauty += maxFreq - minFreq;
            }
        }

        return totalBeauty;
    }
}
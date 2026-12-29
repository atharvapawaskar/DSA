class Solution {
    public int minElement(int[] nums) {
        
        int minEle = Integer.MAX_VALUE;
       
        

        for(int i=0;i<nums.length;i++){
            
            int sum = 0;
            int temp = nums[i];

            while(temp>0){
                sum += temp%10;
                temp/=10;
            }

            minEle = Math.min(minEle,sum);

        }
        return minEle;
    }
}
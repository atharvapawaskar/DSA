class Solution {
    public boolean canAllocate(int[] nums,int k,long limit){

        int numUsed = 1;

        int currentNum = 0;

        for(int num : nums){

            if(currentNum + num <= limit){
                currentNum += num;
            }else{
                numUsed++;
                currentNum = num;
            }

            if(numUsed > k){
                return false;
            }
        }

        return true;

    }
    public int splitArray(int[] nums, int k) {
        int n= nums.length;

        if(k>n){
            return -1;
        }

        long low =0;
        long high=0;

        for(int num:nums){
            low = Math.max(low,num);

            high += num;
        }

        while(low<high){
            long mid = low + (high-low)/2;

            if(canAllocate(nums,k,mid)){
                high=mid;
            }else{
                low = mid+1;
            }
        }
        return (int)low;
    }
}
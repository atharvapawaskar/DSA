class Solution {
    public int alternateDigitSum(int n) {
        
        int count = 0;
        int temp = n;

        while(temp>0){
            count++;
            temp /= 10;
        }

        int sum = 0;

        while(n>0){

            int digit = n%10;

            if(count%2==1){
                sum+= digit;
            }else{
                sum-=digit;
            }
            count--;
            n/=10;
        }
        return sum;
    }
}
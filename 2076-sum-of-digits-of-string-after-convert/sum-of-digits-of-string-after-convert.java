class Solution {
    public int getLucky(String s, int k) {
        
        int sum = 0;

        for(int i=0;i<s.length();i++){

            int num = s.charAt(i) - 'a' +1;

            sum += num/10;
            sum += num%10;
        }

        for(int i=1;i<k;i++){

            int digitSum = 0;
            
            while(sum>0){
                digitSum += sum%10;
                sum/=10;
            }
            sum=digitSum;
        }
        return sum;
    }
}
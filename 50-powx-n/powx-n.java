class Solution {
    public double myPow(double x, int n) {
        long power = n;

        boolean inverAtEnd = power < 0 && Math.abs(x) < 1;

        if(power < 0){
            power = -power;

            if(!inverAtEnd){
                x = 1/x;
            }
        }

        double result = 1.0;

        while(power>0){

            if(power%2 == 1){
                result = result * x;
            }
            x = x * x;
            power /= 2;
        }

        if(inverAtEnd){
            result = 1/result;
        }

        return result;
    }
}
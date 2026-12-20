class Solution {
    public int myAtoi(String s) {
        int i = 0;
        int n = s.length();

        long result = 0;

        while(i<n && s.charAt(i)==' '){
            i++;
        }

        int sign = 1;
        if(i<n && (s.charAt(i)=='+'  || s.charAt(i)=='-')){
            if(s.charAt(i)=='-'){
               sign =-1;
            }
             i++;
        }

         long limit = (sign == 1) 
                     ? Integer.MAX_VALUE 
                     : 2147483648L;

        while(i<n && s.charAt(i)>='0' && s.charAt(i)<='9'){
            int digit = s.charAt(i) - '0';

               if(result > (limit - digit) / 10) {
                return (sign == 1) 
                       ? Integer.MAX_VALUE 
                       : Integer.MIN_VALUE;
            }

            result = result * 10 + digit;
            i++;
        }

        long signedValue = sign*result;

        if(signedValue >= Integer.MAX_VALUE){
            return Integer.MAX_VALUE;
        }
        if(signedValue <= Integer.MIN_VALUE){
            return Integer.MIN_VALUE;
        }

        return (int)(sign*result);
    }
}
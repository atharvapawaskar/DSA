class Solution {
    public int romanToInt(String s) {
        Map<Character,Integer> romanValues = new HashMap<>();

        romanValues.put('I',1);
        romanValues.put('V',5);
        romanValues.put('X',10);
        romanValues.put('L',50);
        romanValues.put('C',100);
        romanValues.put('D',500);
        romanValues.put('M',1000);

        int result = 0;

        for(int index = 0;index<s.length();index++){

            int currentValue = romanValues.get(s.charAt(index));

            if(index+1<s.length()
                && currentValue < romanValues.get(s.charAt(index+1))){
                    result -= currentValue;
                }else{
                    result += currentValue;
                }
        }

        return result;
    }
}
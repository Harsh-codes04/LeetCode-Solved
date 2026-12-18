class Solution {
    public int getvalue(char ch){
            if(ch == 'I') return 1;
            else if(ch =='V') return 5;
            else if(ch =='X') return 10;
            else if(ch =='L') return 50;
            else if(ch =='C') return 100;
            else if(ch =='D') return 500;
            else  return 1000;
        }
    public int romanToInt(String s) {
        int sum = 0;
        for(int i = 0;i<s.length();i++){
            int curr = getvalue(s.charAt(i));

            if(i+1<s.length() && curr<getvalue(s.charAt(i+1))){
                sum -= curr;
            }
            else{
                sum += curr;
            }
        }
      
    return sum;
    }
}
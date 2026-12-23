class Solution {
     int count(int s){
          s=s*2;
    if(s>0){
        count(s--);
    }
    return s;
     }
    public boolean isPowerOfTwo(int n) {
        return n > 0 && (n & (n - 1)) == 0;
    }
}
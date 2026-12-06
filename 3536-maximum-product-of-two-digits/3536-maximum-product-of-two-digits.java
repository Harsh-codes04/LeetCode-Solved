class Solution {
    public int maxProduct(int n) {
        int max1 = 0;
        int max2 = 0;
        while(n>0){
      int lastdigit = n%10;
      if(lastdigit>max1){
        max2 = max1;
        max1 = lastdigit;
      }
      else if(lastdigit>max2){
        max2 = lastdigit;
      }
      n = n/10;
        }
      return max1*max2;
    }
}
class Solution {
    public int[] getSneakyNumbers(int[] nums) {
        int arr[] = new int[2];
        int count = 0;
        for(int i = 0;i<nums.length;i++){
            int j = i+1;
           while(j<nums.length){
            if(nums[i]==nums[j]){
                arr[count]=nums[i];
                count++;
                break;
            }
            j++;
           }
        }
        
        return arr;
    }
}
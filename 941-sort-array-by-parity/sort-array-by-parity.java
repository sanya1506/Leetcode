class Solution {
    public int[] sortArrayByParity(int[] nums) {
        int n= nums.length;
        int even[]= new int[n];
        int odd[] = new int[n];
        int e = 0;
        int f= 0;
        for(int i = 0; i< nums.length; i++){
            if(nums[i]% 2 == 0){
                even[e++]= nums[i];
            }
            else{
                odd[f++]= nums[i];
            }
        }
 int[] ans= new int[nums.length];
int  k=0;
 for(int i= 0; i< e; i++){
    ans[k++]= even[i];
 }
 for (int i =0; i< f; i++){
    ans[k++]=odd[i];
 }
 return ans;
    }
}
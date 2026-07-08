class Solution {
    public static void main(String[] args) {
        int[] nums={2,7,9,3,1};
        Solution obj=new Solution();
        int ans=obj.rob(nums);
        System.out.println(ans);
    }
    public int rob(int[] nums) {
        int odd=0,even=0;
        for(int i=0;i<nums.length;i++){
            if(i%2==0){
                even+=nums[i];
            }
            else{
                odd+=nums[i];
            }
        }
        return Math.max(odd, even);
    }
}
class Solution {
    public int[] twoSum(int[] nums, int target) {
        int []ans={-1,-1};
        // int a=0;int b=0;
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            if(map.containsKey(nums[i])){
                ans[0]=map.get(nums[i]);ans[1]=i;
            }else{
                map.put(target-nums[i],i);
            }
        }
        return ans;
    }
}

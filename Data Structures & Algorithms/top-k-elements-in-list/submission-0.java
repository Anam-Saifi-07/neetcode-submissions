class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            if(!map.containsKey(nums[i])){
                map.put(nums[i], 1);
            }else{
                map.put(nums[i], map.get(nums[i])+1);
            }
        }
        List<Integer> ans=new ArrayList<>();
        List<Map.Entry<Integer,Integer>> entries=new ArrayList<>(map.entrySet());
        entries.sort((a, b) -> b.getValue().compareTo(a.getValue())); 

        for(int i=0;i<k;i++){
            ans.add(entries.get(i).getKey());
        }
        int[] array = ans.stream().mapToInt(Integer::intValue).toArray();
        return array;

    }
}

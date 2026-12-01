class Solution {
    public int singleNumber(int[] nums) {
        
        HashMap<Integer,Integer> map = new HashMap<>();

        for(int num : nums)
        {
            map.put(num,map.getOrDefault(num,0)+1);
        }

        for(Map.Entry<Integer,Integer> value:map.entrySet())
        {
            if(value.getValue()==1)
            {
                return value.getKey();
            }
        }
        return -1;
    }
}
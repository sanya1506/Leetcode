class Solution {
    public int[] twoSum(int[] nums, int target) {
      HashMap<Integer, Integer> Map = new HashMap<>();
      for(int i=0; i< nums.length; i++){
        int first= nums[i];
        int second = target - first;
        if(Map.containsKey(second)){
            return new int[]{Map.get(second), i};

        }
        Map.put(first, i);
      }
      return new int[]{};
            }
        }
        
    
class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        if(nums == null || nums.length ==0){
            return new int[0];
        }

        HashMap<Integer, Integer> map = new HashMap<>();

        PriorityQueue< Integer> minheap = new PriorityQueue<>(
            (a, b) -> map.get(a) - map.get(b)
        );


        for(int num : nums){
            map.put(num, map.getOrDefault(num, 0)+1); 
        }

        for (int key: map.keySet()){

            minheap.add(key);
            if(minheap.size()>k){
                minheap.poll();
            }        
        }

        int[] res = new int[k];
        for(int i = 0; i< k; i++ ){
            res[i] = minheap.poll(); 
        } 

        return res;


        
    }
}

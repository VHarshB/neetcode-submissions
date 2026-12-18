class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        Map<Integer, Integer> count = new HashMap<>();

        for (int num: nums){
            count.put(num, count.getOrDefault(num, 0 )+1);
            
        }

        Queue<Integer> heap = new PriorityQueue<>
        ((a, b) -> count.get(a) - count.get(b));

        // 3. Add each unique number and kick out the smallest if size > k
        for (int num : count.keySet()) {
            heap.add(num);
            if (heap.size() > k) {
                heap.poll(); 
            }
        }

        // 4. Put the remaining k numbers into the result array
        int[] res = new int[k];
        for (int i = 0; i < k; i++) {
            res[i] = heap.poll();
        }
        return res;
    }
}

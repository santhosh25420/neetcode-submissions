class Solution {
    public int[] dailyTemperatures(int[] temperature) {
        
        Deque<Integer> waiter = new ArrayDeque<>();
        int[] result =new int[temperature.length];

        for(int i=0;i<temperature.length;i++){
            while(!waiter.isEmpty() && temperature[waiter.peek()]<temperature[i]){
                int waiterIndex = waiter.pop();
                result[waiterIndex] = i - waiterIndex;
            }
            waiter.push(i);
        }

        return result;
    }
}

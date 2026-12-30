import java.util.*;

class Solution {
    public int solution(int bridge_length, int weight, int[] truck_weights) {
        
        Queue<Integer> q = new LinkedList<>();
        for(int i = 0; i < bridge_length; i++){
            q.offer(0);
        }
        
        int sum = 0;
        int time = 0;
        int idx = 0;
        
        while(idx < truck_weights.length){
            time++;
            
            int out = q.poll();
            sum -= out;
            
            if(sum + truck_weights[idx] <= weight){
                sum += truck_weights[idx];
                q.offer(truck_weights[idx]);
                idx++;
            } else {
                q.offer(0);
            }
            
        }
        
        
        return time + bridge_length;
    }
}
import java.util.*;

class Solution {
    public int[] solution(int[] prices) {
        
        Queue<Integer> q = new LinkedList<>();
        for(int i : prices){
            q.offer(i);
        }
        
        int[] result = new int[prices.length];
        int idx = 0;
        while(!q.isEmpty()){
            int cnt = 0;
            int price = q.poll();
            for(int num : q){
                cnt++;
                if(num < price){
                    break;
                }
            }
            
            result[idx++] = cnt;
        }
        
        
        return result;
    }
}
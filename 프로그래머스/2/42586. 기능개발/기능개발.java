import java.util.*;

class Solution {
    public int[] solution(int[] progresses, int[] speeds) {
        
        Queue<Integer> q = new LinkedList<>(); 
        List<Integer> list = new LinkedList<>();
        
        for(int i = 0; i < progresses.length; i++){
            int per = (int)Math.ceil((100 - progresses[i]) / (double)speeds[i]);
            if(q.isEmpty() || (!q.isEmpty() && q.peek() >= per)){
                q.offer(per);
            } else {
                list.add(q.size());
                while(!q.isEmpty()){
                    q.poll();
                }
                q.offer(per);
                
            }
        }
        
        list.add(q.size());
        
        int[] result = new int[list.size()];
        
        for(int i = 0; i < list.size(); i++){
            result[i] = list.get(i);
        }
        
        
        return result;
    }
}
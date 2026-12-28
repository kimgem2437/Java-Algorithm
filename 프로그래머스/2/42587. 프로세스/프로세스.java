import java.util.*;

class Solution {
    public int solution(int[] priorities, int location) {
        Queue<Integer> que = new LinkedList<>();
        Queue<Integer> idx = new LinkedList<>();
        int index = 0;
        
        for(int q : priorities){
            que.offer(q);
            idx.offer(index++);
        }
        
        int answer = 0;
        
        while(!que.isEmpty()){
                int q = que.poll();
                int id = idx.poll();
                boolean isok = false;
            
                for(int x : que){
                    if(x > q){
                        isok = true;
                        break;
                    }
                }
            
                if(isok){
                    que.offer(q);
                    idx.offer(id);
                } else {
                    answer++;
                    if(location == id){
                        return answer;
                    }
                }
         }
        
        
        return answer;
    }
}
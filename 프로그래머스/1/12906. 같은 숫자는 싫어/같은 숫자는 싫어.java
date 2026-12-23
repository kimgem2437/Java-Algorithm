import java.util.*;

public class Solution {
    public int[] solution(int[] arr) {
        Deque<Integer> deq = new LinkedList<>();
        
        for(int i = 0; i < arr.length; i++){
            if(!deq.isEmpty() && deq.peekLast() != arr[i]){
                deq.offer(arr[i]);
            } else if(deq.isEmpty()){
                deq.offer(arr[i]);
            }
        }
        
        int[] answer = new int[deq.size()];
        int idx = 0;
        while(!deq.isEmpty()){
            answer[idx] = deq.pop();
            idx++;
        }
        
        return answer;
        
    }
}
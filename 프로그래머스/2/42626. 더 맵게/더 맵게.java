import java.util.*;

class Solution {
    public int solution(int[] scoville, int K) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        int result = 0;

        for(int sc : scoville){
            pq.offer(sc);
        }

        while(!pq.isEmpty()){
            int first = pq.poll();
            if(first >= K){
                return result;
            }
            int second = 0;
            if(!pq.isEmpty()){
                second = pq.poll();
            } else {
                return -1;
            }
            int sc = first + (second * 2);
            pq.offer(sc);
            result++;
        }

        return -1;
    }
}
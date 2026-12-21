import java.util.*;

class Solution {
    public int solution(String[][] clothes) {
        int answer = 1;
        HashMap<String, Integer> map = new HashMap<>();
        
        for(String[] st : clothes){
            String num = st[0];
            String cloth = st[1];
            
            map.put(cloth, map.getOrDefault(cloth, 0) + 1);
        }
        
        for(int cnt : map.values()){
            answer *= cnt + 1;
        }
        return answer - 1;
    }
}
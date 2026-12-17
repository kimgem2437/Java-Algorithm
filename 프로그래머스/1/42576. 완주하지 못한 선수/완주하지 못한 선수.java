import java.util.*;

class Solution {
    public String solution(String[] participant, String[] completion) {
        
        StringBuilder sb = new StringBuilder();
        
        HashMap<String, Integer> map = new HashMap<>();
        
        for(String st : participant){
            map.put(st, map.getOrDefault(st, 0) + 1);
        }
        
        for(String st : completion){
            map.put(st, map.get(st) - 1);
        }
        
        for(String key : map.keySet()){
            if(map.get(key) != 0){
                sb.append(key);
            }
        }

        return sb.toString();
    }
}
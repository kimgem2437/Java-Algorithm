import java.util.*;

class Solution {
    public int[] solution(String[] genres, int[] plays) {
        HashMap<String, Integer> map = new HashMap<>();
        for(int i = 0; i < genres.length; i++){
            String genre = genres[i];
            int num = plays[i];
            map.put(genre, map.getOrDefault(genre, 0) + num);
        }
        
        List<String> list = new ArrayList<>(map.keySet());
        list.sort((a, b) -> map.get(b) - map.get(a));
        
        HashMap<String, List<Integer>> songs = new HashMap<>();
        
        for(int i = 0; i < plays.length; i++){
            if(!songs.containsKey(genres[i])){
                songs.put(genres[i], new ArrayList<>());
            }
            songs.get(genres[i]).add(i);
        }
        
        List<Integer> result = new ArrayList<>();
        
        for(String st : list){
            List<Integer> idxList = songs.get(st);
            
            idxList.sort((a,b) -> {
                if(plays[a] == plays[b]){
                    return a - b;
                }
                return plays[b] - plays[a];
            });
            
            for(int i = 0; i < Math.min(2, idxList.size()); i++){
                result.add(idxList.get(i));
            }
        }
        
        int[] answer = new int[result.size()];
        
        for(int i = 0; i < result.size(); i++){
            answer[i] = result.get(i);
        }
        
        return answer;
    }
}
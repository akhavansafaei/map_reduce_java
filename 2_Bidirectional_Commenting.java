import java.util.*;
import java.util.Map.Entry;

public class BidirectionalCommenting {
    
    // Map stage
    public static List<Map.Entry<String, Integer>> map(String comment) {
        String[] fields = comment.split("\t");
        String src_id = fields[2];
        String dst_id = fields[3];
        List<Map.Entry<String, Integer>> keyValues = new ArrayList<>();
        
        if (src_id.compareTo(dst_id) < 0) {
            keyValues.add(new AbstractMap.SimpleEntry<>(src_id + "\t" + dst_id, 1));
            keyValues.add(new AbstractMap.SimpleEntry<>(dst_id + "\t" + src_id, -1));
        } else {
            keyValues.add(new AbstractMap.SimpleEntry<>(dst_id + "\t" + src_id, 1));
            keyValues.add(new AbstractMap.SimpleEntry<>(src_id + "\t" + dst_id, -1));
        }
        
        return keyValues;
    }
    
    // Shuffle and Sort stage
    public static Map<String, List<Integer>> shuffleAndSort(List<Map.Entry<String, Integer>> mappedData) {
        Map<String, List<Integer>> shuffledData = new HashMap<>();
        
        for (Map.Entry<String, Integer> entry : mappedData) {
            String key = entry.getKey();
            Integer value = entry.getValue();
            
            if (!shuffledData.containsKey(key)) {
                shuffledData.put(key, new ArrayList<>());
            }
            shuffledData.get(key).add(value);
        }
        
        return shuffledData;
    }
    
    // Reduce stage
    public static List<String> reduce(Map<String, List<Integer>> shuffledData) {
        List<String> output = new ArrayList<>();
        
        for (Map.Entry<String, List<Integer>> entry : shuffledData.entrySet()) {
            String key = entry.getKey();
            List<Integer> values = entry.getValue();
            int sum = values.stream().mapToInt(Integer::intValue).sum();
            
            if (sum == 0) {
                output.add(key);
            }
        }
        
        return output;
    }
    
    // Collect Results stage
    public static void collectResults(List<String> reducedData) {
        for (String key : reducedData) {
            System.out.println(key);
        }
    }
   

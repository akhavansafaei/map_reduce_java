import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class MapReduce {
    // Map stage
    public static List<Pair<Integer, Pair<Integer, Integer>>> map(List<Comment> comments, Map<Integer, User> users) {
        List<Pair<Integer, Pair<Integer, Integer>>> mappedData = new ArrayList<>();
        for (Comment comment : comments) {
            int srcId = comment.getSrcId();
            int dstId = comment.getDstId();
            String srcGender = users.get(srcId).getGender();
            String dstGender = users.get(dstId).getGender();
            int value = srcGender.equals(dstGender) ? 1 : -1;
            mappedData.add(new Pair<>(srcId, new Pair<>(value, 1)));
        }
        return mappedData;
    }

    // Shuffle and Sort stage
    public static Map<Integer, List<Pair<Integer, Integer>>> shuffleAndSort(List<Pair<Integer, Pair<Integer, Integer>>> mappedData) {
        Map<Integer, List<Pair<Integer, Integer>>> shuffledData = new HashMap<>();
        for (Pair<Integer, Pair<Integer, Integer>> pair : mappedData) {
            int key = pair.getFirst();
            int value = pair.getSecond().getFirst();
            int secondValue = pair.getSecond().getSecond();
            List<Pair<Integer, Integer>> values = shuffledData.getOrDefault(key, new ArrayList<>());
            values.add(new Pair<>(value, secondValue));
            shuffledData.put(key, values);
        }
        return shuffledData;
    }

    // Reduce stage
    public static List<Integer> reduce(Map<Integer, List<Pair<Integer, Integer>>> shuffledData) {
        List<Integer> output = new ArrayList<>();
        for (int key : shuffledData.keySet()) {
            int sum1 = 0;
            int sum2 = 0;
            for (Pair<Integer, Integer> pair : shuffledData.get(key)) {
                sum1 += pair.getFirst();
                sum2 += pair.getSecond();
            }
            if (sum1 == sum2) {
                output.add(key);
            }
        }
        return output;
    }

    // Collect Results stage
    public static List<String> collectResults(List<Integer> reducedData, Map<Integer, User> users) {
        List<String> results = new ArrayList<>();
        for (int key : reducedData) {
            String name = users.get(key).getName();
            results.add(name);
        }
        return results;
    }

    public static void main(String[] args) {
        // Assuming the comments and users data are available
        List<Comment> comments = new ArrayList<>();
        // Populate comments list with data

        Map<Integer, User> users = new HashMap<>();
        // Populate users map with data

        List<Pair<Integer, Pair<Integer, Integer>>> mappedData = map(comments, users);
        Map<Integer, List<Pair<Integer, Integer>>> shuffledData = shuffleAndSort(mappedData);
        List<Integer> reducedData = reduce(shuffledData);
        List<String> results = collectResults(reducedData, users);

        // Display the results
        for (String name : results) {
            System.out.println(name);
        }
    }
}

class Comment {
    private int srcId;
    private int dstId;

    public Comment(int srcId, int dstId) {
        this.srcId = srcId;
        this.dstId = dstId;
    }

    public int getSrcId() {
        return srcId;
    }

    public int getDstId() {
        return dstId;
    }
}

class User {
    private String name;
    private String gender;

    public User(String name, String gender) {
        this.name = name;
        this.gender = gender;
    }

    public String getName() {
        return name;
    }

    public String getGender() {
        return gender;
    }
}

class Pair<T, U> {
    private T first;
    private U second;

    public Pair(T first, U second) {
        this.first = first;
        this.second = second;
    }

    public T getFirst() {
        return first;
    }

    public U getSecond() {
        return second;
    }
}

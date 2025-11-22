import java.util.*;
import java.io.*;

public class CommentAnalysis {
    public static void main(String[] args) throws IOException {
        // Read comments data file
        File commentsFile = new File("comments.txt");
        Scanner commentsScanner = new Scanner(commentsFile);

        // Create a map for storing mapped data
        Map<Integer, List<Integer>> mappedData = new HashMap<>();

        // Map stage
        while (commentsScanner.hasNextLine()) {
            String line = commentsScanner.nextLine();
            String[] fields = line.split("\t");

            int srcId = Integer.parseInt(fields[2]);
            int dstId = Integer.parseInt(fields[3]);

            // Create key-value pair
            if (!mappedData.containsKey(srcId)) {
                mappedData.put(srcId, new ArrayList<>());
            }
            mappedData.get(srcId).add(dstId);
        }

        commentsScanner.close();

        // Shuffle and Sort stage
        Map<Integer, List<Integer>> shuffledData = new TreeMap<>(mappedData);

        // Reduce stage
        Map<Integer, Integer> reducedData = new HashMap<>();
        for (Map.Entry<Integer, List<Integer>> entry : shuffledData.entrySet()) {
            int srcId = entry.getKey();
            List<Integer> dstIds = entry.getValue();

            Set<Integer> uniqueDstIds = new HashSet<>(dstIds);
            int count = uniqueDstIds.size();

            int value = (count > 3) ? 1 : 0;
            reducedData.put(srcId, value);
        }

        // Collect Results stage
        for (Map.Entry<Integer, Integer> entry : reducedData.entrySet()) {
            int srcId = entry.getKey();
            int value = entry.getValue();

            if (value == 1) {
                System.out.println("User ID: " + srcId);
            }
        }
    }
}


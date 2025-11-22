# MapReduce Java Examples

A collection of MapReduce implementations in Java for analyzing social network comment data. This project demonstrates the MapReduce programming model for processing and analyzing user interaction patterns.

## Overview

This repository contains three different MapReduce implementations that analyze comment data from a social network:

1. **Comment Analysis** - Identifies active commenters
2. **Bidirectional Commenting** - Finds mutual commenting relationships
3. **Gender-Based Comment Analysis** - Analyzes commenting patterns based on user gender

## Programs

### 1. Comment Analysis (`1_Comment_Analysis.java`)

**Purpose**: Identifies users who have commented on posts from more than 3 unique users.

**Algorithm**:
- **Map**: Groups destination user IDs by source user ID
- **Shuffle/Sort**: Organizes mapped data by source ID
- **Reduce**: Counts unique destination users for each source user
- **Output**: User IDs of those who commented to more than 3 unique users

**Input Format**: Tab-separated file (`comments.txt`) with fields:
```
[field1]	[field2]	[srcId]	[dstId]
```

**How to Run**:
```bash
javac 1_Comment_Analysis.java
java CommentAnalysis
```

### 2. Bidirectional Commenting (`2_Bidirectional_Commenting.java`)

**Purpose**: Identifies pairs of users who have commented on each other's posts (bidirectional commenting relationships).

**Algorithm**:
- **Map**: Creates ordered user pairs with directional indicators (+1/-1)
- **Shuffle/Sort**: Groups values by user pair
- **Reduce**: Identifies pairs where sum equals 0 (both directions exist)
- **Output**: User ID pairs with bidirectional commenting

**Input Format**: Tab-separated comment data with source and destination IDs.

**How to Run**:
```bash
javac 2_Bidirectional_Commenting.java
java BidirectionalCommenting
```

### 3. Gender-Based Comment Analysis (`3_map_reduce.java`)

**Purpose**: Finds users who comment equally to same-gender and different-gender users.

**Algorithm**:
- **Map**: Assigns +1 for same-gender comments, -1 for different-gender comments
- **Shuffle/Sort**: Groups comment data by source user ID
- **Reduce**: Identifies users where same-gender count equals different-gender count
- **Output**: Names of users with balanced gender-based commenting

**Input Format**: Requires Comment and User data structures with:
- Comment: srcId, dstId
- User: name, gender

**How to Run**:
```bash
javac 3_map_reduce.java
java MapReduce
```

## MapReduce Pattern

All programs follow the standard MapReduce workflow:

1. **Map Stage**: Transform input data into key-value pairs
2. **Shuffle and Sort Stage**: Group and organize mapped data by keys
3. **Reduce Stage**: Aggregate values for each key to produce results
4. **Collect Results Stage**: Format and output final results

## Data Structures

### Comment
```java
class Comment {
    private int srcId;  // Source user ID
    private int dstId;  // Destination user ID
}
```

### User
```java
class User {
    private String name;
    private String gender;
}
```

### Pair
```java
class Pair<T, U> {
    private T first;
    private U second;
}
```

## Requirements

- Java Development Kit (JDK) 8 or higher
- Input data files in the appropriate format

## Input Data Format

For programs 1 and 2, prepare a `comments.txt` file with tab-separated values:
```
timestamp	commentId	srcUserId	dstUserId	[other fields...]
```

For program 3, data structures need to be populated programmatically in the code.

## Educational Purpose

These implementations demonstrate:
- The MapReduce programming paradigm
- Data processing patterns for social network analysis
- User interaction pattern detection
- Aggregation and filtering techniques

## Notes

- Program 1 reads from a file (`comments.txt`)
- Programs 2 and 3 use in-memory data structures (modify as needed for file input)
- All programs output results to standard output (console)

## License

This project is provided for educational purposes.

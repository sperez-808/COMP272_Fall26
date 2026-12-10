# Assignment 8 — Graphs (70 points)

**COMP 272: Data Structures II**

This is an individual assignment.

This assignment contains two graph problems. In both of them, you represent a situation as a graph, and you answer the question by **traversing** the graph with a depth-first search (DFS) or a breadth-first search (BFS).

---

## Files

| File | Purpose |
|---|---|
| `ProblemSolutions.java` | Contains the two methods you write: `canFinish()` (Problem 1) and `numGroups()` (Problem 2). |
| `Main.java` | The public tests. **Do not modify this file.** |

Add your **name and section number** as a comment at the top of `ProblemSolutions.java`.

---

## Problem 1 — Master Programmer (35 points)

To reach your goal of becoming a *master programmer*, you need to complete `n` certification exams, each on a specific topic. Some exams have prerequisites: you must pass certain exams before you can take others.

The `n` exams are the nodes of a **directed graph**, numbered from `0` to `n - 1`. Each prerequisite is a directed edge between the two exams involved.

You are given a 2-dimensional array `prerequisites`, where `prerequisites[i] = [a, b]` means that you must pass exam `b` **before** you can take exam `a`. For example, the pair `[0, 1]` means that to take exam `0`, you must first pass exam `1`.

Implement the method:

```java
public boolean canFinish(int numExams, int[][] prerequisites)
```

Return `true` if you can complete all the exams. Otherwise, return `false`. This happens when the prerequisites form a **cycle**: each exam of the cycle requires another exam of the same cycle, so none of them can ever be taken first.

The provided method `getAdjList()` builds the adjacency list of the graph for you.

**Example 1**

```text
Input:  numExams = 2, prerequisites = [[1,0]]
Output: true
```

There are 2 exams. To take exam `1`, you must first pass exam `0`. This is possible: there is no cycle.

**Example 2**

```text
Input:  numExams = 2, prerequisites = [[1,0],[0,1]]
Output: false
```

There are 2 exams. To take exam `1`, you must first pass exam `0`, and to take exam `0`, you must first pass exam `1`. This is impossible: the prerequisites form a cycle.

**Notes**

- An exam that is its own prerequisite (for example `[0, 0]`) is a cycle.
- If there are no prerequisites, all the exams can be completed.

---

## Problem 2 — Number of Groups (35 points)

There are `n` people. Some of them are connected as friends. If person `a` is connected to person `b`, and person `b` is connected to person `c`, then `a`, `b` and `c` are all in the same **group**.

Not all the people are necessarily connected to each other, so there can be one or more separate groups.

This is a graph problem: people are the nodes, and an edge between two people means that they are connected. The graph is **undirected** and is given as an **adjacency matrix**:

- `adjMatrix[i][j] == 1` means that people `i` and `j` are connected;
- `adjMatrix[i][j] == 0` means that they are not directly connected.

Because the graph is undirected, the matrix is symmetric: `adjMatrix[i][j] == adjMatrix[j][i]`.

The graph is not necessarily connected: it can be made of one or more separate pieces, called **connected components**. Each component is one group.

Implement the method:

```java
public int numGroups(int[][] adjMatrix)
```

It returns the number of groups (connected components).

**Example 1**

```text
Input:  adjMatrix = [[0,1,0],
                     [1,0,0],
                     [0,0,0]]
Output: 2
```

The graph has 3 nodes (`0` to `2`). Nodes `0` and `1` are connected, and node `2` is not connected to anyone. This forms two groups: `{0, 1}` and `{2}`.

**Example 2**

```text
Input:  adjMatrix = [[0,0,0],
                     [0,0,0],
                     [0,0,0]]
Output: 3
```

Nobody is connected, so each of the 3 people forms a group alone.

**Example 3**

```text
Input:  adjMatrix = [[0,1,1],
                     [1,0,0],
                     [1,0,0]]
Output: 1
```

Node `0` is connected to node `1` and to node `2`. All three people are therefore in one large group.

**Notes**

- The diagonal (`adjMatrix[i][i]`) can be `0` or `1`. Either way, every person belongs to their own group.
- An empty matrix (no people) has `0` groups.

---

## Running the public tests

The starter code compiles as provided. To run the tests:

```text
javac *.java
java Main            # all problems
java Main exams      # Problem 1 only
java Main groups     # Problem 2 only
```

Before you write any code, every test fails with `not implemented`. This is normal:

```text
  FAIL  example 1: [[1,0]] -> true  (not implemented: Implement canFinish())
```

When a method runs but returns a wrong result, the line shows the **expected** value and the value your code **returned**:

```text
  FAIL  cycle of length 3 -> false  -> expected <false> but got <true>
```

When this happens, open `Main.java`, find the test with the same name, draw its graph on paper, and trace your code on it by hand.

---

## Grading

Your code must pass all the tests in `Main.java`. Keep in mind, however, that passing the tests does not guarantee that your code is correct or efficient: your work is graded on test results, correctness, and efficiency.

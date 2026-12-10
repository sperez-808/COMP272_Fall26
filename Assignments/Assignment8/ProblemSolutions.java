/******************************************************************
 *
 *   YOUR NAME / SECTION NUMBER
 *
 *   Assignment 8 - Graphs
 *
 *   This java file contains the solutions for:
 *     - Problem 1: Master Programmer  -> canFinish()
 *     - Problem 2: Number of Groups   -> numGroups()
 *
 ********************************************************************/

import java.util.ArrayList;

public class ProblemSolutions {

    // Value stored in the adjacency matrix when two people are connected.
    private static final int CONNECTED = 1;

    // Positions inside one prerequisite pair [exam, prerequisite].
    private static final int EXAM = 0;
    private static final int PREREQUISITE = 1;


    /**
     * Method canFinish
     *
     * You need to complete 'numExams' certification exams, numbered
     * 0 to numExams - 1. Some exams have prerequisites:
     *
     *     prerequisites[i] = [a, b]  means that you must pass exam b
     *                                before you can take exam a.
     *
     * The exams are the nodes of a DIRECTED graph, and each prerequisite
     * is a directed edge. All the exams can be completed if, and only if,
     * this graph has NO cycle.
     *
     * Return true if all the exams can be completed, and false otherwise.
     *
     *   Example 1:  numExams = 2, prerequisites = [[1,0]]        -> true
     *   Example 2:  numExams = 2, prerequisites = [[1,0],[0,1]]  -> false
     *
     * The method getAdjList() below builds the adjacency list of the
     * graph for you.
     *
     * Hint: a depth-first search (DFS) finds a cycle when it reaches a
     * node that is still on the current path. Give each node one of three
     * states (not visited yet, on the current path, finished), and use
     * named constants for these states.
     *
     * @param numExams      number of exams (nodes 0 to numExams - 1)
     * @param prerequisites pairs [a, b]: exam b must be passed before exam a
     * @return true if every exam can be completed, false otherwise
     */
    public boolean canFinish(int numExams, int[][] prerequisites) {

        ArrayList<ArrayList<Integer>> adjList = getAdjList(numExams, prerequisites);

        // ADD YOUR CODE HERE - DO NOT FORGET TO ADD YOUR NAME / SECTION
        // NUMBER AT THE TOP OF THE FILE.

        throw new UnsupportedOperationException(
                "not implemented: Implement canFinish()");
    }


    /**
     * Method getAdjList  (PROVIDED - you do not need to modify it)
     *
     * Builds the adjacency list of the prerequisite graph.
     * adjList.get(b) is the list of exams that require exam b, so every
     * edge goes from a prerequisite to an exam that needs it.
     *
     * @param numNodes      number of nodes in the graph
     * @param prerequisites pairs [a, b]: exam b must be passed before exam a
     * @return the adjacency list of the graph
     */
    private ArrayList<ArrayList<Integer>> getAdjList(int numNodes, int[][] prerequisites) {

        ArrayList<ArrayList<Integer>> adjList = new ArrayList<>();

        for (int node = 0; node < numNodes; node++) {
            adjList.add(new ArrayList<>());
        }

        for (int i = 0; i < prerequisites.length; i++) {
            int exam = prerequisites[i][EXAM];
            int prerequisite = prerequisites[i][PREREQUISITE];
            adjList.get(prerequisite).add(exam);
        }

        return adjList;
    }


    /**
     * Method numGroups
     *
     * There are n people, numbered 0 to n - 1. adjMatrix is the n x n
     * adjacency matrix of an UNDIRECTED graph:
     *
     *     adjMatrix[i][j] == 1  means that people i and j are connected,
     *     adjMatrix[i][j] == 0  means that they are not directly connected.
     *
     * Because the graph is undirected, the matrix is symmetric:
     * adjMatrix[i][j] == adjMatrix[j][i].
     *
     * If a is connected to b, and b is connected to c, then a, b and c are
     * in the same group. Return the number of groups, that is, the number
     * of connected components of the graph.
     *
     *   Example 1:  [[0,1,0],[1,0,0],[0,0,0]]  -> 2   (groups {0,1} and {2})
     *   Example 2:  [[0,0,0],[0,0,0],[0,0,0]]  -> 3   (nobody is connected)
     *   Example 3:  [[0,1,1],[1,0,0],[1,0,0]]  -> 1   (everybody is in one group)
     *
     * Notes:
     *   - The diagonal (adjMatrix[i][i]) can be 0 or 1. A person always
     *     belongs to their own group in both cases.
     *   - An empty matrix (n = 0) has 0 groups.
     *
     * Hint: start a DFS or a BFS from every person who has not been
     * visited yet. Each new search that you start discovers one new group.
     * Use the constant CONNECTED to test the values of the matrix.
     *
     * @param adjMatrix n x n adjacency matrix of an undirected graph
     * @return the number of groups (connected components)
     */
    public int numGroups(int[][] adjMatrix) {

        int numNodes = adjMatrix.length;

        // ADD YOUR CODE HERE - DO NOT FORGET TO ADD YOUR NAME / SECTION
        // NUMBER AT THE TOP OF THE FILE.

        throw new UnsupportedOperationException(
                "not implemented: Implement numGroups()");
    }

}

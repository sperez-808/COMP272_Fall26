/******************************************************************
 *
 *   Assignment 8 - Graphs: public tests for canFinish() and numGroups().
 *
 *   DO NOT MODIFY THIS FILE.
 *
 *   Compile and run:
 *       javac *.java
 *       java Main            # all problems
 *       java Main exams      # Problem 1 only (canFinish)
 *       java Main groups     # Problem 2 only (numGroups)
 *
 ********************************************************************/

public class Main {

    private static final String ALL = "all";
    private static final String EXAMS = "exams";
    private static final String GROUPS = "groups";

    // Results of the current problem
    private static int sectionPassed = 0;
    private static int sectionFailed = 0;

    // Results of all problems
    private static int totalPassed = 0;
    private static int totalFailed = 0;


    public static void main(String[] args) {

        String which = ALL;
        if (args.length > 0) {
            which = args[0].toLowerCase();
        }

        System.out.println("Assignment 8 - Public tests");
        System.out.println("===========================");

        if (which.equals(ALL) || which.equals(EXAMS)) {
            runCanFinishTests();
        }
        if (which.equals(ALL) || which.equals(GROUPS)) {
            runNumGroupsTests();
        }

        System.out.println();
        System.out.println("TOTAL: " + totalPassed + " passed, " + totalFailed
                + " failed (of " + (totalPassed + totalFailed) + ")");
    }


    /*********************************************************
     *  Problem 1 - Master Programmer: canFinish()
     *********************************************************/

    private static void runCanFinishTests() {

        startSection("Problem 1 - canFinish()");

        testCanFinish("example 1: [[1,0]] -> true",
                2, new int[][]{{1, 0}}, true);

        testCanFinish("example 2: [[1,0],[0,1]] -> false",
                2, new int[][]{{1, 0}, {0, 1}}, false);

        testCanFinish("no prerequisites at all -> true",
                4, new int[0][0], true);

        testCanFinish("long chain 0 -> 1 -> 2 -> 3 -> 4 -> true",
                5, new int[][]{{1, 0}, {2, 1}, {3, 2}, {4, 3}}, true);

        testCanFinish("exam is its own prerequisite [[0,0]] -> false",
                1, new int[][]{{0, 0}}, false);

        testCanFinish("cycle of length 3 -> false",
                3, new int[][]{{0, 1}, {1, 2}, {2, 0}}, false);

        // exam 3 needs exams 1 and 2; exams 1 and 2 both need exam 0
        testCanFinish("shared prerequisite (diamond) is not a cycle -> true",
                4, new int[][]{{1, 0}, {2, 0}, {3, 1}, {3, 2}}, true);

        // part A: 0 -> 1 (no cycle);  part B: 2 -> 3 -> 4 -> 2 (cycle)
        testCanFinish("cycle in a second, separate part of the graph -> false",
                5, new int[][]{{1, 0}, {3, 2}, {4, 3}, {2, 4}}, false);

        testCanFinish("several independent chains -> true",
                6, new int[][]{{1, 0}, {3, 2}, {5, 4}, {5, 3}}, true);

        testCanFinish("same prerequisite listed twice -> true",
                2, new int[][]{{1, 0}, {1, 0}}, true);

        endSection("Problem 1");
    }


    /*********************************************************
     *  Problem 2 - Number of Groups: numGroups()
     *********************************************************/

    private static void runNumGroupsTests() {

        startSection("Problem 2 - numGroups()");

        testNumGroups("example 1: groups {0,1} and {2} -> 2",
                new int[][]{
                        {0, 1, 0},
                        {1, 0, 0},
                        {0, 0, 0}}, 2);

        testNumGroups("example 2: nobody is connected -> 3",
                new int[][]{
                        {0, 0, 0},
                        {0, 0, 0},
                        {0, 0, 0}}, 3);

        testNumGroups("example 3: everybody in one group -> 1",
                new int[][]{
                        {0, 1, 1},
                        {1, 0, 0},
                        {1, 0, 0}}, 1);

        testNumGroups("friend-of-a-friend chain 0-1-2-3 -> 1",
                new int[][]{
                        {0, 1, 0, 0},
                        {1, 0, 1, 0},
                        {0, 1, 0, 1},
                        {0, 0, 1, 0}}, 1);

        testNumGroups("1s on the diagonal do not change the answer -> 2",
                new int[][]{
                        {1, 1, 0},
                        {1, 1, 0},
                        {0, 0, 1}}, 2);

        testNumGroups("six people, groups {0,3} {1,2,5} {4} -> 3",
                new int[][]{
                        {0, 0, 0, 1, 0, 0},
                        {0, 0, 1, 0, 0, 0},
                        {0, 1, 0, 0, 0, 1},
                        {1, 0, 0, 0, 0, 0},
                        {0, 0, 0, 0, 0, 0},
                        {0, 0, 1, 0, 0, 0}}, 3);

        testNumGroups("single person -> 1",
                new int[][]{{0}}, 1);

        testNumGroups("empty matrix (no people) -> 0",
                new int[0][0], 0);

        endSection("Problem 2");
    }


    /*********************************************************
     *  Test helpers
     *********************************************************/

    private static void testCanFinish(String name, int numExams,
                                      int[][] prerequisites, boolean expected) {
        try {
            ProblemSolutions solutions = new ProblemSolutions();
            boolean actual = solutions.canFinish(numExams, prerequisites);
            report(name, expected == actual,
                    "-> expected <" + expected + "> but got <" + actual + ">");
        } catch (UnsupportedOperationException e) {
            report(name, false, "(" + e.getMessage() + ")");
        } catch (RuntimeException e) {
            report(name, false, "-> threw " + e);
        }
    }

    private static void testNumGroups(String name, int[][] adjMatrix, int expected) {
        try {
            ProblemSolutions solutions = new ProblemSolutions();
            int actual = solutions.numGroups(adjMatrix);
            report(name, expected == actual,
                    "-> expected <" + expected + "> but got <" + actual + ">");
        } catch (UnsupportedOperationException e) {
            report(name, false, "(" + e.getMessage() + ")");
        } catch (RuntimeException e) {
            report(name, false, "-> threw " + e);
        }
    }

    private static void report(String name, boolean success, String failureMessage) {
        if (success) {
            sectionPassed++;
            System.out.println("  PASS  " + name);
        } else {
            sectionFailed++;
            System.out.println("  FAIL  " + name + "  " + failureMessage);
        }
    }

    private static void startSection(String title) {
        sectionPassed = 0;
        sectionFailed = 0;
        System.out.println();
        System.out.println(title);
    }

    private static void endSection(String label) {
        System.out.println(label + " public tests: " + sectionPassed + " passed, "
                + sectionFailed + " failed (of " + (sectionPassed + sectionFailed) + ")");
        totalPassed = totalPassed + sectionPassed;
        totalFailed = totalFailed + sectionFailed;
    }
}

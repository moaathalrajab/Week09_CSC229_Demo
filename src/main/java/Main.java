/**
 * @author Ronald Levantini
 * DATE: 20251023
 * DESC: Find a triangle numbers divisors greater than a specified number
 */

import java.util.Iterator;
import java.util.LinkedList;

public class Main {
    public static void main(String[] args) {
        //m = 100, n = sensible start value = 100
        homework09ProblemSolvingMethod(100,100);

        //73,920 is the first with 112 divisors
    }

    /**
     * homework09ProblemMethod</p>
     * recursively finds the next triangle number and</br>
     * checks if its number of divisors supersedes 'm'
     * @param m the target divisor count
     * @param n the starting natural number from which the triangle number is derived
     */
    public static void homework09ProblemSolvingMethod(int m, int n) {
        int sum = Homework09.recursiveSum(n);
        int divisorCount = Homework09.divisorCount(sum);

        //base case
        if (divisorCount >= m) {
            System.out.println("number: " + n + ", the triangle number of " +
                    "n :" + sum + ", divisor count of triangle number: " + divisorCount +
                    "  \n\nLucky Numbers!: " + "\n");
            Iterator<Integer> iterator = Homework09.divisorList(sum).iterator();
            while (iterator.hasNext())
                System.out.print(iterator.next() + "  ");
        }

        else {
            homework09ProblemSolvingMethod(m,n + 1);
        }
    }
}

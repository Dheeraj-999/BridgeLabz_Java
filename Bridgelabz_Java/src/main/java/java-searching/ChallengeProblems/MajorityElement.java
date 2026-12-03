/*
 * Problem: Majority Element
 * Find the element that appears more than n/2 times in the array.
 *
 * Name: Dheeraj Buchha
 * Date: 09/10/2026
 */

package main.java.java-searching.ChallengeProblems;

public class MajorityElement {
    // Boyer-Moore majority vote
    public static int majority(int[] arr) {
        int candidate = arr[0], count = 0;
        for (int num : arr) {
            if (count == 0) candidate = num; // pick new candidate
            count += (num == candidate) ? 1 : -1;
        }
        return candidate;
    }

    public static void main(String[] args) {
        int[] arr = {2, 2, 1, 1, 2, 2, 2};
        System.out.println("Majority: " + majority(arr));
    }
}

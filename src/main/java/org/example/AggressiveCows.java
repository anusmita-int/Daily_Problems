
package org.example;

import java.util.Arrays;
import java.util.Scanner;

public class AggressiveCows {

    public static boolean ispossible(int[] arr, int k, int least) {

        int first = arr[0];
        int count = 1;

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] - first >= least) {
                first = arr[i];
                count++;

                if (count >= k) {
                    return true;
                }
            }
        }

        return false;
    }

    public static int maximumdistance(int[] arr, int k) {

        Arrays.sort(arr);

        int n = arr.length;

        int low = 0;
        int high = arr[n - 1] - arr[0];

        int ans = 0;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (ispossible(arr, k, mid)) {

                ans = mid;
                low = mid + 1;

            } else {

                high = mid - 1;
            }
        }

        return ans;
    }

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            System.out.println("Enter the number of stalls:");

            int n = sc.nextInt();

            if (n < 2) {
                System.out.println("At least 2 stalls are required.");
                return;
            }

            int[] arr = new int[n];

            System.out.println("Enter the stall positions:");

            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }

            System.out.println("Enter the number of cows:");

            int k = sc.nextInt();

            if (k < 2 || k > n) {
                System.out.println("Invalid number of cows.");
                return;
            }

            int result = maximumdistance(arr, k);

            System.out.println("Maximum minimum distance: " + result);
        }
        catch (java.util.InputMismatchException e) {
            System.out.println("Invalid input! Please enter integers only.");
        }
    }
}

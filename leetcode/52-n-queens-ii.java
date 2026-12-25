/*
 * N-Queens II
 * Difficulty: Hard
 *
 * The n-queens puzzle is the problem of placing n queens on an n x n chessboard such that no two queens attack each other.

Given an integer n, return the number of distinct solutions to the n-queens puzzle.

 
Example 1:

Input: n = 4
Output: 2
Explanation: There are two distinct solutions to the 4-queens puzzle as shown.


Example 2:

Input: n = 1
Output: 1


 
Constraints:


	1 <= n <= 9


 */

class Solution {
    private int ans = 0;

    private void placeQueen(
        int n,
        boolean[] ld,
        boolean[] rd,
        boolean[] col,
        int row
    ) {
        if (row == n) {
            ans++;
            return;
        }

        for (int j = 0; j < n; j++) {
            int leftDiagonal = n - 1 + row - j;
            int rightDiagonal = row + j;

            if (col[j] || ld[leftDiagonal] || rd[rightDiagonal])
                continue;

            col[j] = true;
            ld[leftDiagonal] = true;
            rd[rightDiagonal] = true;

            placeQueen(n, ld, rd, col, row + 1);

            col[j] = false;
            ld[leftDiagonal] = false;
            rd[rightDiagonal] = false;
        }
    }

    public int totalNQueens(int n) {
        boolean[] ld = new boolean[2 * n - 1];
        boolean[] rd = new boolean[2 * n - 1];
        boolean[] col = new boolean[n];

        placeQueen(n, ld, rd, col, 0);

        return ans;
    }
}
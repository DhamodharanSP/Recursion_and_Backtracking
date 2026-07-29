package Recursion.LeetCode.Q51_N_Queens;

import java.util.Scanner;

public class BruteForce
{
    public static void fillCells(int[][] safe, int x, int y)
    {
        int n = safe.length;
        //horizontal
        for(int j=0;j<n;++j)
            safe[x][j]++;
        //vertical
        for(int i=0;i<n;++i)
            safe[i][y]++;
        safe[x][y]--;
        //main diagonal
        int i = x, j = y;
        while(i < n && j < n)
        {
            safe[i][j]++;
            i++; j++;
        }
        safe[x][y]--;
        i = x; j = y;
        while(i >= 0 && j >=0)
        {
            safe[i][j]++;
            i--; j--;
        }
        safe[x][y]--;

        //secondary diagonal
        i = x; j = y;
        while(i < n && j >=0)
        {
            safe[i][j]++;
            i++; j--;
        }
        safe[x][y]--;
        i = x; j = y;
        while(i >= 0 && j < n)
        {
            safe[i][j]++;
            i--; j++;
        }
        safe[x][y]--;
    }

    public static void emptyCells(int[][] safe, int x, int y)
    {
        int n = safe.length;
        //horizontal
        for(int j=0;j<n;++j)
            safe[x][j]--;
        //vertical
        for(int i=0;i<n;++i)
            safe[i][y]--;
        safe[x][y]++;
        //main diagonal
        int i = x, j = y;
        while(i < n && j < n)
        {
            safe[i][j]--;
            i++; j++;
        }
        safe[x][y]++;
        i = x; j = y;
        while(i >= 0 && j >=0)
        {
            safe[i][j]--;
            i--; j--;
        }
        safe[x][y]++;

        //secondary diagonal
        i = x; j = y;
        while(i < n && j >=0)
        {
            safe[i][j]--;
            i++; j--;
        }
        safe[x][y]++;
        i = x; j = y;
        while(i >= 0 && j < n)
        {
            safe[i][j]--;
            i--; j++;
        }
        safe[x][y]++;
    }

    public static void solveNqueens(char[][] board, int[][] safe, int n, int col)
    {
        if(col == n)
        {
            for(int i=0;i<n;++i)
            {
                for(int j=0;j<n;++j)
                    System.out.print(board[i][j]+" ");
                System.out.println();
            }
            System.out.println();
            return;
        }
        for(int row=0;row<n;++row)
        {
            if(safe[row][col] == 0)
            {
                fillCells(safe, row, col);
                board[row][col] = 'Q';
                solveNqueens(board, safe, n, col+1);
                board[row][col] = '.';
                emptyCells(safe, row, col);
            }
        }
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter size of the chess board: ");
        int n = in.nextInt();
        char[][] board = new char[n][n];
        for(int i=0;i<n;++i)
        {
            for(int j=0;j<n;++j)
                board[i][j] = '.';
        }
        int[][] safe = new int[n][n];
        solveNqueens(board, safe, n, 0);
    }
}

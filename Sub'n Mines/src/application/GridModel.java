package application;

import java.util.Random;

public class GridModel {
    private int size;
    private boolean[][] mines;  
    private int mineCount; 

    public GridModel(int size, int mineCount) {
        this.size = size;
        this.mineCount = mineCount;
        mines = new boolean[size][size];
        placeMines();  // random placed mines
    }

 // random placed mines on the grid
    private void placeMines() {
        Random random = new Random();
        int minesPlaced = 0;

        while (minesPlaced < mineCount) {
            int row = random.nextInt(size);
            int col = random.nextInt(size);

            if (!mines[row][col]) {
                mines[row][col] = true;
                minesPlaced++;
            }
        }
    }

    // check if a mine is on a square
    public boolean isMine(int row, int col) {
        return mines[row][col];
    }

    public int getSize() {
        return size;
    }
}


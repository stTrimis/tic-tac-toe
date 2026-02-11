package com.stltrimis.tictactoe;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class SimpleAI {

    private Random random = new Random();

    public int[] getAIMove(char[][] board){
        List<int[]> emptyCells = new ArrayList<>();

        for(int i=0; i<3; i++){
            for(int j=0; j<3; j++){
                if(board[i][j] == ' '){
                    emptyCells.add(new int[]{i, j});
                }
            }
        }
        if(emptyCells.isEmpty()) return null;

        return emptyCells.get(random.nextInt(emptyCells.size()));
    }
}

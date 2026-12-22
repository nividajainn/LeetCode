class Solution {
    public boolean isValidSudoku(char[][] board) {

        // set will store unique entries
        HashSet<String> set = new HashSet<>();

        // traverse whole 9x9 board
        for(int i = 0; i < 9; i++) {
            for(int j = 0; j < 9; j++) {

                // current cell value
                char num = board[i][j];

                // ignore empty cells
                if(num != '.') {

                   //check row col and box
                    String row = num + " in row " + i;
                    String col = num + " in col " + j;
                    String box = num + " in box " + i/3 + "-" + j/3;
                    
                    //agar num uss row ya col ya box me hai already to add nhi hogi
                    if(set.contains(row) ||
                       set.contains(col) ||
                       set.contains(box)) {
                        return false;
                    }

                    set.add(row);
                    set.add(col);
                    set.add(box);
                }
            }
        }

        // no duplicate found
        return true;
    }
}
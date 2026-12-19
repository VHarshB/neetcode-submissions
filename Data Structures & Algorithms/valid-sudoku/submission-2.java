class Solution {
    public boolean isValidSudoku(char[][] board) {

        int n = board.length;

        HashSet <Character>[] rows = new HashSet[n];
        HashSet <Character>[] col = new HashSet[n];
        HashSet <Character>[] box = new HashSet[n];         

        for (int i = 0; i < n; i++){

            rows[i] = new HashSet<>();
            col[i] = new HashSet<>();
            box[i] = new HashSet<>();



            // intitalize all hasset to 0
        }

        for (int r = 0; r< n; r++){
            for (int c = 0; c< n; c++){

                char val = board[r][c];

                if (val == '.'){
                    continue;
                }

                if (rows[r].contains(val)){
                    return false;
                }
                rows[r].add(val);

                 if (col[c].contains(val)){
                    return false;
                }
                col[c].add(val);

                int boxformula = (r/3)*3+(c/3);

                if (box[boxformula].contains(val)){
                    return false;
                }
                box[boxformula].add(val);
            }

        }
        
            return true;

    }
}

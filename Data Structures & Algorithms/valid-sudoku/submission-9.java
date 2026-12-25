class Solution {
    public boolean isValidSudoku(char[][] board) {

        int n = board.length;

        HashSet<Character>[] row = new HashSet[n];
        HashSet<Character>[] col = new HashSet[n];
        HashSet<Character>[] box = new HashSet[n];
        
        for (int i = 0; i <n; i++){
            row[i] =new HashSet<>();
            col[i] =new HashSet<>();
            box[i] =new HashSet<>();
        
        }

        for (int r=0; r<n; r++){
            for (int c = 0; c <n; c++){

                Character val = board[r][c];

                if (val == '.'){
                    continue;
                }

                int boxid = (r/3)*3+(c/3);

                if(row[r].contains(val) || col[c].contains(val) || box[boxid].contains(val)){
                    return false;
                }

                row[r].add(val);
                col[c].add(val);
                box[boxid].add(val);
            }
        }

        return true;


    }
}

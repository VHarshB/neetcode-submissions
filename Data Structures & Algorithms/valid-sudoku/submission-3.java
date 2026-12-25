class Solution {
    public boolean isValidSudoku(char[][] board) {

        int n = board.length;

        HashSet<Character>[] row = new HashSet<>(n);
        HashSet<Character>[] col = new HashSet<>(n);
        HashSet<Character>[] box = new HashSet<>(n);

        for(int i = 0; i <n; i++){
            row[i] = new HashSet<>();
            row[i] = new HashSet<>();
        }

        for (int r = 0; r <n; r++){
            for(int c = 0; c<n; c++){

                if(conatins('.')){
                    continue;
                }

                if(contains(c)){
                    return false;
                }

                add.values;
                
                if (box 3/c*3*3/r) 
            }
        }

        
    }
}

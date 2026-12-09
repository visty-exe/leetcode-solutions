class Solution {
    public boolean isExist(char[][] board, int i, int j, char[] word, int index) {
        if (i < 0 || j < 0 || i >= board.length || j >= board[0].length) {
            return false;
        }

        if (board[i][j] == '*' || board[i][j] != word[index]) {
            return false;
        }
        if (index == word.length - 1) {
            return true;
        }

        char ch = board[i][j];
        board[i][j] = '*';
        boolean res = isExist(board, i + 1, j, word, index + 1) ||
                isExist(board, i - 1, j, word, index + 1) ||
                isExist(board, i, j + 1, word, index + 1) ||
                isExist(board, i, j - 1, word, index + 1);
        board[i][j] = ch;

        return res;
    }

    public boolean exist(char[][] board, String word) {
        char[] word_arr = word.toCharArray();
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (board[i][j] == word_arr[0] && isExist(board, i, j, word_arr, 0)) {
                    return true;
                }
            }
        }
        return false;
    }
}
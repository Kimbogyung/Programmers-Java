class Solution {
    public int[][] solution(int[] num_list, int n) {
        int row = num_list.length/n;
        int column = n;
        int index = 0;
        
        int[][] answer = new int[row][column];
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < column; j++) {
                answer[i][j] = num_list[index++];
            }
        }
        return answer;
    }
}
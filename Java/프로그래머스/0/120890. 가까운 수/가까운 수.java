class Solution {
    public int solution(int[] array, int n) {
        int answer = 0;
        int min = 100;
        for (int i = 0; i < array.length; i++) {
            int n1 = array[i] - n;
            if (n1 < 0) { //음수일 경우에 양수로 바꿔놔
                n1 *= -1;
            }
            if (min > n1 || min == n1 &&array[i] < answer) {
                min = n1;
                answer = array[i];
            }
        }
        return answer;
    }
}
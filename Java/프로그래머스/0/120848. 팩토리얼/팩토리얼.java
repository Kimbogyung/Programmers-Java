class Solution {
    public int solution(int n) {
        int answer = 1;
        int P = 1;
        while(answer <= n) {
            answer = 1;
            for (int i = P; i > 0; i--) {
                answer *= i;
            }
            P++;
        }
        answer = P-2;
        return answer;
    }
}
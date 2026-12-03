class Solution {
    public int solution(int[] common) {
        int answer = 0;
        int sum1 = (common[1]-common[0]);
        int sum2 = (common[2] - common[1]);
        
        if (sum1 == sum2) {
            answer = common[common.length-1] + sum1;
        }
        else {
            int div = common[1] / common[0];
            answer = common[common.length-1] * div;
        }
        return answer;
    }
}
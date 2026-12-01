class Solution {
    public int solution(int num, int k) {
        int answer = -1;
        int temp = num;
        int count = 0;
        
        while (temp > 0) {
            count++;
            temp /= 10;
        }
        int[] numList = new int [count];
        for (int i = count-1; i >= 0; i--) {
            numList[i] = num % 10;
            num /= 10;
            if (numList[i] == k) {
                answer = i + 1;
            }
            
        }
        return answer;
    }
}